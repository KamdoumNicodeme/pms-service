for (const [name, value] of Object.entries({
  DashboardComponent,
  NzTabsModule,
  MockMyTasksDashboardComponent,
  MockTeamTasksDashboardComponent,
})) {
  if (value === undefined) {
    throw new Error(`${name} is undefined`);
  }
}
