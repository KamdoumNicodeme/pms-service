beforeEach(async () => {
  slaMetrics.getTeamMetrics.mockReset();
  slaMetrics.getTeamMetrics.mockReturnValue(of(result([])));

  TestBed.configureTestingModule({
    providers: [{ provide: SlaMetricsService, useValue: slaMetrics }],
  });

  TestBed.overrideComponent(TeamTasksDashboardComponent, {
    set: {
      imports: [NgxChartsModule, NzSkeletonModule, MockTasksListComponent],
    },
  });

  await TestBed.compileComponents();

  fixture = TestBed.createComponent(TeamTasksDashboardComponent);
  component = fixture.componentInstance;
  fixture.componentRef.setInput('tasks', EMPTY_PAGEABLE);
});
