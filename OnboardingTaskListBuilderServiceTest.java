readonly conflictResolved = computed((): boolean => {
  const entry = this.entry();
  const childrenToReview = entry.children.filter(
    child => child.needsAttention,
  );

  if (childrenToReview.length > 0) {
    return childrenToReview.every(
      child => child.resolution.reviewed,
    );
  }

  return entry.needsAttention && entry.resolution.reviewed;
});
