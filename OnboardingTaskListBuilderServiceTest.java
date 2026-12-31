readonly completedChecks = computed(() =>
  Object.values(this.form().getRawValue())
    .filter(Boolean).length
);
