protected readonly readOnly = linkedSignal(() => {
  const currentTask = this.currentTask();
  const actualTask = this.actualTask();
  const username = this.currentUser()?.preferred_username;

  const task =
    actualTask?.userTaskIdentifier === currentTask.userTaskIdentifier
      ? actualTask
      : currentTask;

  return (
    !username ||
    task.assigneeDetails?.username !== username ||
    task.status === TaskStatus.COMPLETED.toString() ||
    task.status === TaskStatus.REJECTED.toString()
  );
});
