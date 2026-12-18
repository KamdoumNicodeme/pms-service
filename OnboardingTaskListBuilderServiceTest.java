beforeEach(() => {
  jest.resetAllMocks();

  TestBed.configureTestingModule({
    providers: [
      { provide: SlaMetricsService, useValue: slaMetrics },
    ],
  });
});

function createComponent(): MyTasksDashboardComponent {
  const component = TestBed.runInInjectionContext(
    () => new MyTasksDashboardComponent(),
  );

  component.ngOnInit();
  return component;
}
