import { provideHttpClient } from '@angular/common/http';
import {
  HttpTestingController,
  provideHttpClientTesting,
} from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { DataSlaMetricsService } from './data-sla-metrics.service';

describe('DataSlaMetricsService', () => {
  let service: DataSlaMetricsService;
  let http: HttpTestingController;

  const response = {
    filterApplied: {
      assignee: null,
      processName: 'client-profiling-process',
      status: 'OPENED',
      groupBy: null,
    },
    buckets: [],
  };

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        DataSlaMetricsService,
        provideHttpClient(),
        provideHttpClientTesting(),
      ],
    });

    service = TestBed.inject(DataSlaMetricsService);
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    http.verify();
  });

  it('appelle le global Team Tasks sans groupBy', () => {
    let result: unknown;

    service.getTeamMetrics('client-profiling').subscribe((value) => {
      result = value;
    });

    const req = http.expectOne(
      (request) =>
        request.url.endsWith(
          '/sla-metrics/team-leader/client-profiling',
        ) && !request.params.has('groupBy'),
    );

    expect(req.request.method).toBe('GET');
    req.flush(response);
    expect(result).toEqual(response);
  });

  it('envoie groupBy=assignee pour Team Tasks', () => {
    service.getTeamMetrics('client-profiling', 'assignee').subscribe();

    const req = http.expectOne(
      (request) =>
        request.url.endsWith(
          '/sla-metrics/team-leader/client-profiling',
        ) &&
        request.params.get('groupBy') === 'assignee',
    );

    expect(req.request.method).toBe('GET');
    req.flush(response);
  });

  it('envoie groupBy=userTaskName pour Team Tasks', () => {
    service.getTeamMetrics('client-profiling', 'userTaskName').subscribe();

    const req = http.expectOne(
      (request) =>
        request.url.endsWith(
          '/sla-metrics/team-leader/client-profiling',
        ) &&
        request.params.get('groupBy') === 'userTaskName',
    );

    expect(req.request.method).toBe('GET');
    req.flush(response);
  });

  it('appelle le global My Tasks sans groupBy', () => {
    service.getMySlaMetrics('client-profiling').subscribe();

    const req = http.expectOne(
      (request) =>
        request.url.endsWith('/sla-metrics/me/client-profiling') &&
        !request.params.has('groupBy'),
    );

    expect(req.request.method).toBe('GET');
    req.flush(response);
  });

  it('envoie groupBy=userTaskName pour My Tasks', () => {
    service
      .getMySlaMetrics('client-profiling', 'userTaskName')
      .subscribe();

    const req = http.expectOne(
      (request) =>
        request.url.endsWith('/sla-metrics/me/client-profiling') &&
        request.params.get('groupBy') === 'userTaskName',
    );

    expect(req.request.method).toBe('GET');
    req.flush(response);
  });
});
