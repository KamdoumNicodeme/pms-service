beforeEach(() => {
  jest.resetAllMocks();

  TestBed.configureTestingModule({
    providers: [
      { provide: SlaMetricsService, useValue: slaMetrics },
    ],
  });
});

function createComponent(): TeamTasksDashboardComponent {
  const component = TestBed.runInInjectionContext(
    () => new TeamTasksDashboardComponent(),
  );

  component.ngOnInit();
  return component;
}
