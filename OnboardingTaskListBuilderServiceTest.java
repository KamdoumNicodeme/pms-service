jest.mock('@swimlane/ngx-charts', () => {
  const { Component, NgModule } =
    jest.requireActual<typeof import('@angular/core')>('@angular/core');

  class MockPieChartComponent {}

  Component({
    selector: 'ngx-charts-pie-chart',
    standalone: true,
    template: '',
    inputs: ['results', 'customColors', 'legend', 'labels'],
  })(MockPieChartComponent);

  class MockStackedBarChartComponent {}

  Component({
    selector: 'ngx-charts-bar-horizontal-stacked',
    standalone: true,
    template: '',
    inputs: ['results', 'customColors', 'legend', 'xAxis', 'yAxis'],
  })(MockStackedBarChartComponent);

  class NgxChartsModule {}

  NgModule({
    imports: [MockPieChartComponent, MockStackedBarChartComponent],
    exports: [MockPieChartComponent, MockStackedBarChartComponent],
  })(NgxChartsModule);

  return { NgxChartsModule };
});
