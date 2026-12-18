import { TestBed } from '@angular/core/testing';
import { of, throwError } from 'rxjs';

import { TeamTasksDashboardComponent } from './team-tasks-dashboard.component';
import { SlaMetricsService } from './sla-metrics.service'; // adapte le chemin

type Bucket = {
  assignee: string | null;
  userTaskName: string | null;
  slaStatus: string;
  count: number;
};

const result = (buckets: Bucket[]) => ({
  filterApplied: {
    assignee: null,
    processName: 'client-profiling-process',
    status: 'OPENED',
    groupBy: null,
  },
  buckets,
});

describe('TeamTasksDashboardComponent', () => {
  const slaMetrics = {
    getTeamMetrics: jest.fn(),
  };

  beforeEach(() => {
    jest.clearAllMocks();

    TestBed.configureTestingModule({
      imports: [TeamTasksDashboardComponent],
      providers: [
        { provide: SlaMetricsService, useValue: slaMetrics },
      ],
    }).overrideComponent(TeamTasksDashboardComponent, {
      set: { template: '', imports: [] },
    });
  });

  function createComponent(): TeamTasksDashboardComponent {
    const fixture = TestBed.createComponent(TeamTasksDashboardComponent);
    fixture.detectChanges(); // calls ngOnInit() and refresh()
    return fixture.componentInstance;
  }

  it('should load all three team metric views', () => {
    slaMetrics.getTeamMetrics.mockReturnValue(of(result([])));

    const component = createComponent();

    expect(slaMetrics.getTeamMetrics).toHaveBeenCalledTimes(3);
    expect(slaMetrics.getTeamMetrics).toHaveBeenCalledWith(
      'client-profiling',
      undefined,
    );
    expect(slaMetrics.getTeamMetrics).toHaveBeenCalledWith(
      'client-profiling',
      'assignee',
    );
    expect(slaMetrics.getTeamMetrics).toHaveBeenCalledWith(
      'client-profiling',
      'userTaskName',
    );
    expect(component.loading()).toBe(false);
  });

  it('should prepare the overview and both stacked charts', () => {
    slaMetrics.getTeamMetrics.mockImplementation(
      (_caseType: string, groupBy?: string) => {
        if (groupBy === 'assignee') {
          return of(result([
            {
              assignee: null,
              userTaskName: null,
              slaStatus: 'OK',
              count: 2,
            },
            {
              assignee: 'alice',
              userTaskName: null,
              slaStatus: 'BREACHED',
              count: 1,
            },
          ]));
        }

        if (groupBy === 'userTaskName') {
          return of(result([
            {
              assignee: null,
              userTaskName: 'Review documents',
              slaStatus: 'WITH_PENDING_REASON',
              count: 2,
            },
          ]));
        }

        return of(result([
          {
            assignee: null,
            userTaskName: null,
            slaStatus: 'OK',
            count: 2,
          },
          {
            assignee: null,
            userTaskName: null,
            slaStatus: 'BREACHED',
            count: 1,
          },
          {
            assignee: null,
            userTaskName: null,
            slaStatus: 'WITH_PENDING_REASON',
            count: 2,
          },
        ]));
      },
    );

    const component = createComponent();

    expect(component.totalTasks()).toBe(5);
    expect(component.metricCount('OK')).toBe(2);
    expect(component.metricCount('Breached')).toBe(1);

    expect(component.byAssignee().map((entry) => entry.name)).toEqual([
      'Not assigned',
      'alice',
    ]);
    expect(component.byTaskName()[0]).toEqual({
      name: 'Review documents',
      series: [{ name: 'With pending reason', value: 2 }],
    });
  });

  it('should expose empty datasets when there are no tasks', () => {
    slaMetrics.getTeamMetrics.mockReturnValue(of(result([])));

    const component = createComponent();

    expect(component.overview()).toEqual([]);
    expect(component.byAssignee()).toEqual([]);
    expect(component.byTaskName()).toEqual([]);
    expect(component.totalTasks()).toBe(0);
    expect(component.loading()).toBe(false);
  });

  it('should expose an error and stop loading when a request fails', () => {
    slaMetrics.getTeamMetrics.mockReturnValue(
      throwError(() => new Error('Backend error')),
    );

    const component = createComponent();

    expect(component.error()).toBe(true);
    expect(component.loading()).toBe(false);
  });
});


import { TestBed } from '@angular/core/testing';
import { of, throwError } from 'rxjs';

import { MyTasksDashboardComponent } from './my-tasks-dashboard.component';
import { SlaMetricsService } from './sla-metrics.service'; // adapte le chemin

type Bucket = {
  assignee: string | null;
  userTaskName: string | null;
  slaStatus: string;
  count: number;
};

const result = (buckets: Bucket[]) => ({
  filterApplied: {
    assignee: 'jdoe',
    processName: 'client-profiling-process',
    status: 'OPENED',
    groupBy: null,
  },
  buckets,
});

describe('MyTasksDashboardComponent', () => {
  const slaMetrics = {
    getMySlaMetrics: jest.fn(),
  };

  beforeEach(() => {
    jest.clearAllMocks();

    TestBed.configureTestingModule({
      imports: [MyTasksDashboardComponent],
      providers: [
        { provide: SlaMetricsService, useValue: slaMetrics },
      ],
    }).overrideComponent(MyTasksDashboardComponent, {
      set: { template: '', imports: [] },
    });
  });

  function createComponent(): MyTasksDashboardComponent {
    const fixture = TestBed.createComponent(MyTasksDashboardComponent);
    fixture.detectChanges(); // calls ngOnInit() and refresh()
    return fixture.componentInstance;
  }

  it('should load the personal overview and task name grouping', () => {
    slaMetrics.getMySlaMetrics.mockReturnValue(of(result([])));

    const component = createComponent();

    expect(slaMetrics.getMySlaMetrics).toHaveBeenCalledTimes(2);
    expect(slaMetrics.getMySlaMetrics).toHaveBeenCalledWith(
      'client-profiling',
      undefined,
    );
    expect(slaMetrics.getMySlaMetrics).toHaveBeenCalledWith(
      'client-profiling',
      'userTaskName',
    );
    expect(component.loading()).toBe(false);
  });

  it('should group personal metrics by task name', () => {
    slaMetrics.getMySlaMetrics.mockImplementation(
      (_caseType: string, groupBy?: string) => {
        if (groupBy === 'userTaskName') {
          return of(result([
            {
              assignee: 'jdoe',
              userTaskName: 'Review documents',
              slaStatus: 'OK',
              count: 3,
            },
            {
              assignee: 'jdoe',
              userTaskName: 'Review documents',
              slaStatus: 'BREACHED',
              count: 1,
            },
          ]));
        }

        return of(result([
          {
            assignee: 'jdoe',
            userTaskName: null,
            slaStatus: 'OK',
            count: 3,
          },
          {
            assignee: 'jdoe',
            userTaskName: null,
            slaStatus: 'BREACHED',
            count: 1,
          },
        ]));
      },
    );

    const component = createComponent();

    expect(component.totalTasks()).toBe(4);
    expect(component.metricCount('OK')).toBe(3);
    expect(component.metricCount('Breached')).toBe(1);
    expect(component.byTaskName()).toEqual([
      {
        name: 'Review documents',
        series: [
          { name: 'Breached', value: 1 },
          { name: 'OK', value: 3 },
        ],
      },
    ]);
  });

  it('should expose an empty state when there are no personal tasks', () => {
    slaMetrics.getMySlaMetrics.mockReturnValue(of(result([])));

    const component = createComponent();

    expect(component.overview()).toEqual([]);
    expect(component.byTaskName()).toEqual([]);
    expect(component.totalTasks()).toBe(0);
    expect(component.loading()).toBe(false);
  });

  it('should expose an error and stop loading when a request fails', () => {
    slaMetrics.getMySlaMetrics.mockReturnValue(
      throwError(() => new Error('Backend error')),
    );

    const component = createComponent();

    expect(component.error()).toBe(true);
    expect(component.loading()).toBe(false);
  });
});
