describe('MyTasksDashboardComponent', () => {
  let fixture: ComponentFixture<MyTasksDashboardComponent>;
  let component: MyTasksDashboardComponent;

  const slaMetrics = {
    getMySlaMetrics: jest.fn(),
  };

  beforeEach(async () => {
    slaMetrics.getMySlaMetrics.mockReset();
    slaMetrics.getMySlaMetrics.mockReturnValue(of(result([])));

    await TestBed.configureTestingModule({
      imports: [MyTasksDashboardComponent],
      providers: [{ provide: SlaMetricsService, useValue: slaMetrics }],
    })
      .overrideComponent(MyTasksDashboardComponent, {
        remove: { imports: [TasksListComponent] },
        add: { imports: [MockTasksListComponent] },
      })
      .compileComponents();

    fixture = TestBed.createComponent(MyTasksDashboardComponent);
    component = fixture.componentInstance;
    fixture.componentRef.setInput('tasks', EMPTY_PAGEABLE);
  });

  function tasksList(): MockTasksListComponent {
    return fixture.debugElement.query(
      By.directive(MockTasksListComponent),
    ).componentInstance as MockTasksListComponent;
  }

  it('should render all three dashboard section headings', () => {
    fixture.detectChanges();

    const host = fixture.nativeElement as HTMLElement;
    const headings = Array.from(host.querySelectorAll('h2, h3')).map(
      (heading) => heading.textContent?.trim(),
    );

    expect(headings).toEqual(
      expect.arrayContaining(['Global overview', 'Not assigned', 'My tasks']),
    );
  });

  it('should load the personal overview and task name grouping', () => {
    fixture.detectChanges();

    expect(slaMetrics.getMySlaMetrics).toHaveBeenCalledTimes(2);
    expect(slaMetrics.getMySlaMetrics).toHaveBeenCalledWith(
      'client-profiling',
      'userTaskName',
    );
    expect(component['loading']()).toBe(false);
  });

  it('should group personal metrics by task name', () => {
    const overviewBuckets: Bucket[] = [
      { assignee: 'jdoe', userTaskName: null, slaStatus: 'OK', count: 3 },
      { assignee: 'jdoe', userTaskName: null, slaStatus: 'BREACHED', count: 1 },
    ];

    const groupedBuckets = overviewBuckets.map((bucket) => ({
      ...bucket,
      userTaskName: 'Review documents',
    }));

    slaMetrics.getMySlaMetrics.mockImplementation(
      (_caseType: string, groupBy?: string) =>
        of(result(groupBy === 'userTaskName' ? groupedBuckets : overviewBuckets)),
    );

    fixture.detectChanges();

    expect(component['totalTasks']()).toBe(4);
    expect(component['metricCount']('OK')).toBe(3);
    expect(component['metricCount']('Breached')).toBe(1);
    expect(component['byTaskName']()).toEqual([
      {
        name: 'Review documents',
        series: [
          { name: 'Breached', value: 1 },
          { name: 'OK', value: 3 },
        ],
      },
    ]);
  });

  it('should expose empty datasets when there are no personal tasks', () => {
    fixture.detectChanges();

    expect(component['overview']()).toEqual([]);
    expect(component['byTaskName']()).toEqual([]);
    expect(component['totalTasks']()).toBe(0);
    expect(component['loading']()).toBe(false);
  });

  it('should expose an error and stop loading when a request fails', () => {
    slaMetrics.getMySlaMetrics.mockReturnValue(
      throwError(() => new Error('Backend error')),
    );

    fixture.detectChanges();

    expect(component['error']()).toBe(true);
    expect(component['loading']()).toBe(false);
  });

  describe('Output event forwarding', () => {
    it('should forward filtersChange from the tasks list', () => {
      fixture.detectChanges();
      const emit = jest.spyOn(component.filtersChange, 'emit');
      const filters: TaskSearchRequest = {
        assignees: ['unassigned'],
        page: 1,
        size: 10,
      };

      tasksList().filtersChange.emit(filters);

      expect(emit).toHaveBeenCalledWith(filters);
    });

    it('should forward clickOnTask from the tasks list', () => {
      fixture.detectChanges();
      const emit = jest.spyOn(component.clickOnTask, 'emit');
      const task = {
        caseBusinessIdentifier: 'CASE-001',
        userTaskIdentifier: 123,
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
