const counters = (
  unresolvedConflicts: number,
): ComparisonCounters => ({
  total: 1,
  changes: 1,
  attention: 1,
  reviewed: unresolvedConflicts === 0 ? 1 : 0,
  overridden: 0,
  unresolvedConflicts,
});

//holder

describe('unresolved conflicts', () => {
  it('emits null until every section has reported counters', () => {
    const emitted: Array<{ thirdPartyId: string; count: number | null }> = [];

    component.unResolvedConflictsChange.subscribe(value =>
      emitted.push(value),
    );

    component['counters'].set(new Map());
    fixture.detectChanges();

    expect(emitted.at(-1)?.count).toBeNull();
  });

  it('sums conflicts across sections and emits zero after resolution', () => {
    const emitted: Array<{ thirdPartyId: string; count: number | null }> = [];
    component.unResolvedConflictsChange.subscribe(value =>
      emitted.push(value),
    );

    const sectionIds = component['sections'].map(section => section.id);
    const bySection = new Map(
      sectionIds.map(id => [id, counters(0)]),
    );

    bySection.set(sectionIds[0], counters(1));
    component['counters'].set(new Map(bySection));
    fixture.detectChanges();
    expect(emitted.at(-1)?.count).toBe(1);

    bySection.set(sectionIds[0], counters(0));
    component['counters'].set(new Map(bySection));
    fixture.detectChanges();
    expect(emitted.at(-1)?.count).toBe(0);
  });
});

///policy

describe('unresolved conflicts', () => {
  it('waits for all sections, then emits the total', () => {
    const emitted: Array<number | null> = [];
    component.unResolvedConflictsChange.subscribe(value =>
      emitted.push(value),
    );

    component['counters'].set(new Map());
    fixture.detectChanges();
    expect(emitted.at(-1)).toBeNull();

    const sectionIds = component['sections'].map(section => section.id);
    const bySection = new Map(
      sectionIds.map(id => [id, counters(0)]),
    );

    bySection.set(sectionIds[0], counters(1));
    component['counters'].set(new Map(bySection));
    fixture.detectChanges();
    expect(emitted.at(-1)).toBe(1);

    bySection.set(sectionIds[0], counters(0));
    component['counters'].set(new Map(bySection));
    fixture.detectChanges();
    expect(emitted.at(-1)).toBe(0);
  });
});
//cci
it('allows completion only when policy and every holder have zero conflicts', () => {
  const holderId = component.portalHolders()[0].thirdPartyId;

  component['policyConflicts'].set(0);
  component['holderConflicts'].set(
    new Map([[holderId, 1]]),
  );
  fixture.detectChanges();
  expect(component['canComplete']()).toBe(false);

  component['holderConflicts'].set(
    new Map([[holderId, 0]]),
  );
  fixture.detectChanges();
  expect(component['canComplete']()).toBe(true);

  component['policyConflicts'].set(null);
  fixture.detectChanges();
  expect(component['canComplete']()).toBe(false);
});

//profiling

function completeButton(): HTMLButtonElement {
  const buttons = Array.from(
    fixture.nativeElement.querySelectorAll('button'),
  ) as HTMLButtonElement[];

  const button = buttons.find(
    item => item.textContent?.trim() === 'Complete',
  );

  if (!button) throw new Error('Complete button not found');
  return button;
}

it('disables Complete when CCI reports unresolved conflicts', () => {
  component.setCompletableState(false);
  fixture.detectChanges();

  expect(completeButton().disabled).toBe(true);
});

it('enables Complete when CCI reports no unresolved conflicts', () => {
  component.setCompletableState(true);
  fixture.detectChanges();

  expect(completeButton().disabled).toBe(false);
});

it('does not call the task completion while CCI is invalid', () => {
  const taskComponent = {
    complete: jest.fn(),
  } as unknown as TaskManagement;

  component.taskComponent = taskComponent;
  component.setCompletableState(false);

  component.complete('case-id', 123);

  expect(taskComponent.complete).not.toHaveBeenCalled();
});


describe('unresolved conflicts', () => {
  let fixture: ComponentFixture<HolderProfiling>;
  let component: HolderProfiling;

  const counters = (
    unresolvedConflicts: number,
  ): ComparisonCounters => ({
    total: 1,
    changes: 1,
    attention: 1,
    reviewed: unresolvedConflicts === 0 ? 1 : 0,
    overridden: 0,
    unresolvedConflicts,
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(HolderProfiling);
    component = fixture.componentInstance;
  });

  it('emits null until every section has reported counters', () => {
    const emitted: Array<{
      thirdPartyId: string;
      count: number | null;
    }> = [];

    component.unResolvedConflictsChange.subscribe(value => {
      emitted.push(value);
    });

    component['counters'].set(new Map());
    fixture.detectChanges();

    expect(emitted.at(-1)?.count).toBeNull();
  });

  it('sums conflicts across sections and emits zero after resolution', () => {
    const emitted: Array<{
      thirdPartyId: string;
      count: number | null;
    }> = [];

    component.unResolvedConflictsChange.subscribe(value => {
      emitted.push(value);
    });

    const sectionIds: string[] =
      component['sections'].map(section => section.id);

    const bySection = new Map<string, ComparisonCounters>(
      sectionIds.map(id => [id, counters(0)]),
    );

    bySection.set(sectionIds[0], counters(1));
    component['counters'].set(new Map(bySection));
    fixture.detectChanges();

    expect(emitted.at(-1)?.count).toBe(1);

    bySection.set(sectionIds[0], counters(0));
    component['counters'].set(new Map(bySection));
    fixture.detectChanges();

    expect(emitted.at(-1)?.count).toBe(0);
  });
});
