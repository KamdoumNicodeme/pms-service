describe('TeamTasksDashboardComponent', () => {
  let fixture: ComponentFixture<TeamTasksDashboardComponent>;
  let component: TeamTasksDashboardComponent;

  const slaMetrics = {
    getTeamMetrics: jest.fn(),
  };

  beforeEach(async () => {
    slaMetrics.getTeamMetrics.mockReset();
    slaMetrics.getTeamMetrics.mockReturnValue(of(result([])));

    await TestBed.configureTestingModule({
      imports: [TeamTasksDashboardComponent],
      providers: [{ provide: SlaMetricsService, useValue: slaMetrics }],
    })
      .overrideComponent(TeamTasksDashboardComponent, {
        remove: { imports: [TasksListComponent] },
        add: { imports: [MockTasksListComponent] },
      })
      .compileComponents();

    fixture = TestBed.createComponent(TeamTasksDashboardComponent);
    component = fixture.componentInstance;
    fixture.componentRef.setInput('tasks', EMPTY_PAGEABLE);
  });

  function tasksList(): MockTasksListComponent {
    return fixture.debugElement.query(
      By.directive(MockTasksListComponent),
    ).componentInstance as MockTasksListComponent;
  }

  it('should render all four dashboard section headings', () => {
    fixture.detectChanges();

    const host = fixture.nativeElement as HTMLElement;
    const headings = Array.from(host.querySelectorAll('h2, h3')).map(
      (heading) => heading.textContent?.trim(),
    );

    expect(headings).toEqual(
      expect.arrayContaining([
        'Global overview',
        'Not assigned',
        'Team tasks',
        'Tasks overview',
      ]),
    );
  });

  it('should load the overview and both team groupings', () => {
    fixture.detectChanges();

    const calls = slaMetrics.getTeamMetrics.mock.calls;

    expect(calls).toHaveLength(3);
    expect(calls.map(([caseType]) => caseType)).toEqual([
      'client-profiling',
      'client-profiling',
      'client-profiling',
    ]);
    expect(calls.map(([, groupBy]) => groupBy)).toEqual(
      expect.arrayContaining([undefined, 'assignee', 'userTaskName']),
    );
  });

  it('should prepare the overview and both stacked charts', () => {
    const overviewBuckets: Bucket[] = [
      { assignee: null, userTaskName: null, slaStatus: 'OK', count: 2 },
      { assignee: null, userTaskName: null, slaStatus: 'BREACHED', count: 1 },
      {
        assignee: null,
        userTaskName: null,
        slaStatus: 'WITH_PENDING_REASON',
        count: 2,
      },
    ];

    const assigneeBuckets: Bucket[] = [
      { assignee: null, userTaskName: null, slaStatus: 'OK', count: 2 },
      { assignee: 'alice', userTaskName: null, slaStatus: 'BREACHED', count: 1 },
    ];

    const taskNameBuckets: Bucket[] = [
      {
        assignee: null,
        userTaskName: 'Review documents',
        slaStatus: 'WITH_PENDING_REASON',
        count: 2,
      },
    ];

    slaMetrics.getTeamMetrics.mockImplementation(
      (_caseType: string, groupBy?: string) => {
        switch (groupBy) {
          case 'assignee':
            return of(result(assigneeBuckets));
          case 'userTaskName':
            return of(result(taskNameBuckets));
          default:
            return of(result(overviewBuckets));
        }
      },
    );

    fixture.detectChanges();

    expect(component['totalTasks']()).toBe(5);
    expect(component['metricCount']('OK')).toBe(2);
    expect(component['metricCount']('Breached')).toBe(1);
    expect(component['byAssignee']()).toEqual(
      expect.arrayContaining([
        {
          name: 'Not assigned',
          series: [{ name: 'OK', value: 2 }],
        },
        {
          name: 'alice',
          series: [{ name: 'Breached', value: 1 }],
        },
      ]),
    );
    expect(component['byTaskName']()).toEqual([
      {
        name: 'Review documents',
        series: [{ name: 'With pending reason', value: 2 }],
      },
    ]);
  });

  it('should expose empty datasets when there are no team tasks', () => {
    fixture.detectChanges();

    expect(component['overview']()).toEqual([]);
    expect(component['byAssignee']()).toEqual([]);
    expect(component['byTaskName']()).toEqual([]);
    expect(component['totalTasks']()).toBe(0);
  });

  it('should show the error state and remove the skeleton when metrics fail', () => {
    slaMetrics.getTeamMetrics.mockReturnValue(
      throwError(() => new Error('Backend error')),
    );

    fixture.detectChanges();

    const host = fixture.nativeElement as HTMLElement;
    expect(component['error']()).toBe(true);
    expect(host.textContent).toContain('Unable to load team metrics.');
    expect(host.querySelector('nz-skeleton')).toBeNull();
  });

  it('should pass the unassigned task list configuration to the child', () => {
    const mockTasks: IPageable<ITask> = {
      ...EMPTY_PAGEABLE,
      totalElements: 5,
    };

    fixture.componentRef.setInput('tasks', mockTasks);
    fixture.componentRef.setInput('loading', true);
    fixture.detectChanges();

    expect(tasksList()).toMatchObject({
      tasks: mockTasks,
      loading: true,
      displayAllTasks: false,
      displaySwitchButton: false,
      displayActions: false,
      displaySelection: false,
      displayMode: 'NOT_ASSIGNED_ONLY',
      assignmentMode: 'DEFAULT',
    });
  });

  describe('Output event forwarding', () => {
    it('should forward filtersChange from the tasks list', () => {
      fixture.detectChanges();
      const emit = jest.spyOn(component.filtersChange, 'emit');
      const filters: TaskSearchRequest = {
        assignees: ['unassigned'],
        page: 0,
        size: 25,
      };

      tasksList().filtersChange.emit(filters);

      expect(emit).toHaveBeenCalledWith(filters);
    });

    it('should forward clickOnTask from the tasks list', () => {
      fixture.detectChanges();
      const emit = jest.spyOn(component.clickOnTask, 'emit');
      const task = {
        caseBusinessIdentifier: 'CASE-002',
        userTaskIdentifier: 456,
      } as ITask;

      tasksList().clickOnTask.emit(task);

      expect(emit).toHaveBeenCalledWith(task);
    });

    it('should forward refresh from the tasks list', () => {
      fixture.detectChanges();
      const emit = jest.spyOn(component.refresh, 'emit');

      tasksList().refresh.emit();

      expect(emit).toHaveBeenCalledTimes(1);
    });
  });
});
