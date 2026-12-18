import { Component, computed, DestroyRef, inject, OnInit, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { NgxChartsModule } from '@swimlane/ngx-charts';
import { forkJoin } from 'rxjs';

// Ajoute ici l'import de ton SlaMetricsService avec l'auto-import de l'IDE.

interface SlaBucket {
  userTaskName: string | null;
  slaStatus: string;
  count: number;
}

interface ChartPoint {
  name: string;
  value: number;
}

interface StackedPoint {
  name: string;
  series: ChartPoint[];
}

const STATUS_NAMES: Record<string, string> = {
  WITH_PENDING_REASON: 'With pending reason',
  PENDING_REASON: 'With pending reason',
  BREACHED: 'Breached',
  WARNING: 'At limit',
  AT_LIMIT: 'At limit',
  ON_TRACK: 'OK',
  OK: 'OK',
};

@Component({
  selector: 'my-tasks-dashboard',
  standalone: true,
  imports: [NgxChartsModule],
  templateUrl: './my-tasks-dashboard.component.html',
  styleUrl: './my-tasks-dashboard.component.scss',
})
export class MyTasksDashboardComponent implements OnInit {
  private readonly slaMetrics = inject(SlaMetricsService);
  private readonly destroyRef = inject(DestroyRef);

  readonly loading = signal(true);
  readonly error = signal(false);
  readonly overview = signal<ChartPoint[]>([]);
  readonly byTaskName = signal<StackedPoint[]>([]);

  readonly legendItems = [
    {
      name: 'With pending reason',
      summaryTitle: 'SLA WITH PENDING REASON',
      summaryDescription: '',
      color: '#a6a6a6',
    },
    {
      name: 'Breached',
      summaryTitle: 'SLA BREACHED',
      summaryDescription: 'Past due date',
      color: '#cc0000',
    },
    {
      name: 'At limit',
      summaryTitle: 'SLA AT LIMIT',
      summaryDescription: 'Approaching Limit (>80% elapsed)',
      color: '#f5b400',
    },
    {
      name: 'OK',
      summaryTitle: 'SLA OK',
      summaryDescription: 'On Track (< 80% elapsed)',
      color: '#219653',
    },
  ];

  readonly chartColors = this.legendItems.map((item) => ({
    name: item.name,
    value: item.color,
  }));

  readonly totalTasks = computed(() =>
    this.overview().reduce((total, item) => total + item.value, 0),
  );

  ngOnInit(): void {
    this.refresh();
  }

  refresh(): void {
    this.loading.set(true);
    this.error.set(false);

    const caseType = 'client-profiling';

    forkJoin({
      overview: this.slaMetrics.getMySlaMetrics(caseType),
      taskNames: this.slaMetrics.getMySlaMetrics(caseType, 'userTaskName'),
    })
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        next: ({ overview, taskNames }) => {
          this.overview.set(this.toPie(overview.buckets ?? []));
          this.byTaskName.set(this.toStacked(taskNames.buckets ?? []));
          this.loading.set(false);
        },
        error: () => {
          this.error.set(true);
          this.loading.set(false);
        },
      });
  }

  metricCount(name: string): number {
    return this.overview().find((item) => item.name === name)?.value ?? 0;
  }

  private toPie(buckets: SlaBucket[]): ChartPoint[] {
    const totals = new Map<string, number>();

    for (const bucket of buckets) {
      const status = this.statusName(bucket.slaStatus);
      totals.set(status, (totals.get(status) ?? 0) + bucket.count);
    }

    return this.orderedStatuses(totals.keys())
      .map((name) => ({ name, value: totals.get(name) ?? 0 }))
      .filter((item) => item.value > 0);
  }

  private toStacked(buckets: SlaBucket[]): StackedPoint[] {
    const groups = new Map<string, Map<string, number>>();

    for (const bucket of buckets) {
      const name = bucket.userTaskName?.trim() || 'Unnamed task';
      const status = this.statusName(bucket.slaStatus);
      const statuses = groups.get(name) ?? new Map<string, number>();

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
        .filter((item) => item.value > 0),
    }));
  }

  private statusName(status: string): string {
    return STATUS_NAMES[status] ?? status;
  }

  private orderedStatuses(statuses: Iterable<string>): string[] {
    const order = ['With pending reason', 'Breached', 'At limit', 'OK'];
    const names = [...statuses];

    return [
      ...order.filter((status) => names.includes(status)),
      ...names.filter((status) => !order.includes(status)),
    ];
  }
}
