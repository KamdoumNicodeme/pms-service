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

  it('should request team metrics without grouping', () => {
    const next = jest.fn();

    service.getTeamMetrics('client-profiling').subscribe(next);

    const request = http.expectOne(
      (req) =>
        req.url.endsWith('/sla-metrics/team-leader/client-profiling') &&
        !req.params.has('groupBy'),
    );

    expect(request.request.method).toBe('GET');
    request.flush(response);
    expect(next).toHaveBeenCalledWith(response);
  });

  it('should request team metrics grouped by assignee', () => {
    service.getTeamMetrics('client-profiling', 'assignee').subscribe();

    const request = http.expectOne(
      (req) =>
        req.url.endsWith('/sla-metrics/team-leader/client-profiling') &&
        req.params.get('groupBy') === 'assignee',
    );

    expect(request.request.method).toBe('GET');
    request.flush(response);
  });

  it('should request team metrics grouped by task name', () => {
    service.getTeamMetrics('client-profiling', 'userTaskName').subscribe();

    const request = http.expectOne(
      (req) =>
        req.url.endsWith('/sla-metrics/team-leader/client-profiling') &&
        req.params.get('groupBy') === 'userTaskName',
    );

    expect(request.request.method).toBe('GET');
    request.flush(response);
  });

  it('should request my metrics without grouping', () => {
    service.getMySlaMetrics('client-profiling').subscribe();

    const request = http.expectOne(
      (req) =>
        req.url.endsWith('/sla-metrics/me/client-profiling') &&
        !req.params.has('groupBy'),
    );

    expect(request.request.method).toBe('GET');
    request.flush(response);
  });

  it('should request my metrics grouped by task name', () => {
    service
      .getMySlaMetrics('client-profiling', 'userTaskName')
      .subscribe();

    const request = http.expectOne(
      (req) =>
        req.url.endsWith('/sla-metrics/me/client-profiling') &&
        req.params.get('groupBy') === 'userTaskName',
    );

    expect(request.request.method).toBe('GET');
    request.flush(response);
  });

  it('should propagate an HTTP error', () => {
    const error = jest.fn();

    service.getTeamMetrics('client-profiling').subscribe({ error });

    const request = http.expectOne(
      (req) =>
        req.url.endsWith('/sla-metrics/team-leader/client-profiling'),
    );

    request.flush(
      { detail: 'Invalid request' },
      { status: 400, statusText: 'Bad Request' },
    );

    expect(error).toHaveBeenCalledWith(
      expect.objectContaining({ status: 400 }),
    );
  });
});






import { TestBed } from '@angular/core/testing';
import { of, throwError } from 'rxjs';

import { DataSlaMetricsService } from './data-sla-metrics.service';
import { SlaMetricsService } from './sla-metrics.service';

describe('SlaMetricsService', () => {
  let service: SlaMetricsService;

  const dataService = {
    getTeamMetrics: jest.fn(),
    getMySlaMetrics: jest.fn(),
  };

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
    jest.clearAllMocks();

    TestBed.configureTestingModule({
      providers: [
        SlaMetricsService,
        { provide: DataSlaMetricsService, useValue: dataService },
      ],
    });

    service = TestBed.inject(SlaMetricsService);
  });

  it('should forward an ungrouped team request', () => {
    dataService.getTeamMetrics.mockReturnValue(of(response));
    const next = jest.fn();

    service.getTeamMetrics('client-profiling').subscribe(next);

    expect(dataService.getTeamMetrics).toHaveBeenCalledWith(
      'client-profiling',
      undefined,
    );
    expect(next).toHaveBeenCalledWith(response);
  });

  it('should forward the assignee grouping', () => {
    dataService.getTeamMetrics.mockReturnValue(of(response));

    service.getTeamMetrics('client-profiling', 'assignee').subscribe();

    expect(dataService.getTeamMetrics).toHaveBeenCalledWith(
      'client-profiling',
      'assignee',
    );
  });

  it('should forward the task name grouping for team metrics', () => {
    dataService.getTeamMetrics.mockReturnValue(of(response));

    service
      .getTeamMetrics('client-profiling', 'userTaskName')
      .subscribe();

    expect(dataService.getTeamMetrics).toHaveBeenCalledWith(
      'client-profiling',
      'userTaskName',
    );
  });

  it('should forward an ungrouped personal request', () => {
    dataService.getMySlaMetrics.mockReturnValue(of(response));

    service.getMySlaMetrics('client-profiling').subscribe();

    expect(dataService.getMySlaMetrics).toHaveBeenCalledWith(
      'client-profiling',
      undefined,
    );
  });

  it('should forward the task name grouping for personal metrics', () => {
    dataService.getMySlaMetrics.mockReturnValue(of(response));

    service
      .getMySlaMetrics('client-profiling', 'userTaskName')
      .subscribe();

    expect(dataService.getMySlaMetrics).toHaveBeenCalledWith(
      'client-profiling',
      'userTaskName',
    );
  });

  it('should complete without a value when the data service fails', () => {
    // Tests the current catchError(() => EMPTY) implementation.
    dataService.getTeamMetrics.mockReturnValue(
      throwError(() => new Error('Backend error')),
    );

    const next = jest.fn();
    const error = jest.fn();
    const complete = jest.fn();

    service.getTeamMetrics('client-profiling').subscribe({
      next,
      error,
      complete,
    });

    expect(next).not.toHaveBeenCalled();
    expect(error).not.toHaveBeenCalled();
    expect(complete).toHaveBeenCalledTimes(1);
  });
});
