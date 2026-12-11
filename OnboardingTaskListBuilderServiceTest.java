readonly conflictResolved = computed((): boolean => {
  const entry = this.entry();

  if (entry.children.length > 0) {
    const hasReviewedChild = entry.children.some(
      child => child.resolution.reviewed,
    );

    return hasReviewedChild && entry.children.every(
      child => !child.needsAttention || child.resolution.reviewed,
    );
  }

  return entry.needsAttention && entry.resolution.reviewed;
});
