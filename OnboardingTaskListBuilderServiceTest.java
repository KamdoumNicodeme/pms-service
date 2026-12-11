readonly toReviewCount = computed(() =>
  this.row().entries.reduce((total, entry) => {
    if (entry.children.length > 0) {
      return total + entry.children.filter(
        child => child.needsAttention && !child.resolution.reviewed,
      ).length;
    }

    return total + Number(
      entry.needsAttention && !entry.resolution.reviewed,
    );
  }, 0),
);
