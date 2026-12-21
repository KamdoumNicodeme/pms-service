switchMap(({ filter }) => {
  this.loadingTasks.set(true);

  return this.#taskService.findAll(filter).pipe(
    finalize(() => this.loadingTasks.set(false)),
  );
}),
