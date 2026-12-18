await TestBed.configureTestingModule({
  imports: [DashboardComponent],
  providers: [
    provideNoopAnimations(),
    { provide: ApplicationUsersService, useValue: appUsersServiceMock },
    { provide: UserService, useValue: { user: userSignal } },
  ],
})
  .overrideComponent(DashboardComponent, {
    set: {
      imports: [
        NzTabsModule,
        MockMyTasksDashboardComponent,
        MockTeamTasksDashboardComponent,
      ],
    },
  })
  .compileComponents();
