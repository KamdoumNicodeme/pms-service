private leaves(): readonly (ComparisonRow | ComparisonEntryRow)[] {
  return this.rows().flatMap<ComparisonRow | ComparisonEntryRow>(row => {
    if (row.kind === 'list') {
      return row.entries.flatMap<ComparisonRow | ComparisonEntryRow>(
        entry => entry.children.length > 0
          ? [...entry.children]
          : [entry],
      );
    }

    if (row.kind === 'group') {
      return [...row.children];
    }

    return [row];
  });
}
