describe('CCI completion guard', () => {
  it('disables Complete when CCI reports unresolved conflicts', async () => {
    await render();

    component.setCompletableState(false);
    fixture.detectChanges();

    expect(completeButton().disabled).toBe(true);
  });

  it('enables Complete when CCI reports no unresolved conflicts', async () => {
    await render();

    component.setCompletableState(true);
    fixture.detectChanges();

    expect(completeButton().disabled).toBe(false);
  });

  it('does not call task completion while CCI is invalid', async () => {
    await render();

    const taskComponent = {
      complete: jest.fn(),
    } as unknown as TaskManagement;

    component.taskComponent = taskComponent;
    component.setCompletableState(false);

    component.complete('case-id', 123);

    expect(taskComponent.complete).not.toHaveBeenCalled();
  });
});
