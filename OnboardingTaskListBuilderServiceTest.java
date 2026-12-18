import { HttpClient, HttpParams } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

export interface SlaMetricsBucket {
  assignee: string | null;
  userTaskName: string | null;
  slaStatus: string;
  count: number;
}

export interface SlaMetricsResult {
  filterApplied: {
    assignee: string | null;
    processName: string;
    status: string;
    groupBy: string | null;
  };
  buckets: SlaMetricsBucket[];
}

export type TeamMetricsGroupBy = 'assignee' | 'userTaskName';

@Injectable({ providedIn: 'root' })
export class SlaMetricsService {
  private readonly http = inject(HttpClient);
  private readonly url = '/sla-metrics/team-leader/client-profiling';

  getTeamMetrics(groupBy?: TeamMetricsGroupBy): Observable<SlaMetricsResult> {
    const params = groupBy
      ? new HttpParams().set('groupBy', groupBy)
      : undefined;

    return this.http.get<SlaMetricsResult>(this.url, { params });
  }
}
