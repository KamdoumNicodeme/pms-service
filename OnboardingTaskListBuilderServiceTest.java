import { Component, DestroyRef, inject, OnInit, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { NgxChartsModule } from '@swimlane/ngx-charts';
import { forkJoin } from 'rxjs';

import {
  SlaMetricsBucket,
  SlaMetricsService,
} from './sla-metrics.service';

interface PiePoint {
  name: string;
  value: number;
}

interface StackedPoint {
  name: string;
  series: PiePoint[];
}

const STATUS_NAMES: Record<string, string> = {
  ON_TRACK: 'OK',
  WARNING: 'At limit',
  BREACHED: 'Breached',
  PENDING_REASON: 'With pending reason',
};

const STATUS_ORDER = [
  'With pending reason',
  'Breached',
  'At limit',
  'OK',
];

@Component({
  selector: 'team-tasks-dashboard',
  standalone: true,
  imports: [NgxChartsModule],
  templateUrl: './team-tasks-dashboard.component.html',
  styleUrl: './team-tasks-dashboard.component.scss',
})
export class TeamTasksDashboardComponent implements OnInit {
  private readonly slaMetrics = inject(SlaMetricsService);
  private readonly destroyRef = inject(DestroyRef);

  readonly loading = signal(true);
  readonly error = signal(false);

  readonly overview = signal<PiePoint[]>([]);
  readonly byAssignee = signal<StackedPoint[]>([]);
  readonly byTaskName = signal<StackedPoint[]>([]);

  readonly chartColors = [
    { name: 'With pending reason', value: '#a6a6a6' },
    { name: 'Breached', value: '#cc0000' },
    { name: 'At limit', value: '#f5b400' },
    { name: 'OK', value: '#219653' },
  ];

  ngOnInit(): void {
    this.refresh();
  }

  /** À appeler après une attribution de tâche, lorsque ce flux sera intégré. */
  refresh(): void {
    this.loading.set(true);
    this.error.set(false);

    forkJoin({
      overview: this.slaMetrics.getTeamMetrics(),
      assignees: this.slaMetrics.getTeamMetrics('assignee'),
      taskNames: this.slaMetrics.getTeamMetrics('userTaskName'),
    })
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        next: ({ overview, assignees, taskNames }) => {
          this.overview.set(this.toPie(overview.buckets ?? []));
          this.byAssignee.set(
            this.toStacked(assignees.buckets ?? [], 'assignee'),
          );
          this.byTaskName.set(
            this.toStacked(taskNames.buckets ?? [], 'userTaskName'),
          );
          this.loading.set(false);
        },
        error: () => {
          this.error.set(true);
          this.loading.set(false);
        },
      });
  }

  private toPie(buckets: SlaMetricsBucket[]): PiePoint[] {
    const totals = new Map<string, number>();

    for (const bucket of buckets) {
      const status = this.statusName(bucket.slaStatus);
      totals.set(status, (totals.get(status) ?? 0) + bucket.count);
    }

    return this.orderedStatuses(totals.keys())
      .map((name) => ({ name, value: totals.get(name) ?? 0 }))
      .filter((point) => point.value > 0);
  }

  private toStacked(
    buckets: SlaMetricsBucket[],
    groupBy: 'assignee' | 'userTaskName',
  ): StackedPoint[] {
    const groups = new Map<string, Map<string, number>>();

    for (const bucket of buckets) {
      const name =
        bucket[groupBy]?.trim() ||
        (groupBy === 'assignee' ? 'Not assigned' : 'Unnamed task');

      const statuses = groups.get(name) ?? new Map<string, number>();
      const status = this.statusName(bucket.slaStatus);

      statuses.set(status, (statuses.get(status) ?? 0) + bucket.count);
      groups.set(name, statuses);
    }

    return [...groups].map(([name, statuses]) => ({
      name,
      series: this.orderedStatuses(statuses.keys())
        .map((status) => ({
          name: status,
          value: statuses.get(status) ?? 0,
        }))
        .filter((point) => point.value > 0),
    }));
  }

  private statusName(status: string): string {
    return STATUS_NAMES[status] ?? status;
  }

  private orderedStatuses(statuses: Iterable<string>): string[] {
    const names = [...statuses];

    return [
      ...STATUS_ORDER.filter((status) => names.includes(status)),
      ...names.filter((status) => !STATUS_ORDER.includes(status)),
    ];
  }
}
