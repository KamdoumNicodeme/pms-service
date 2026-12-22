private toStacked(
  buckets: SlaMetricsBucket[],
  groupBy: 'assignee' | 'userTaskName',
): StackedPoint[] {
  const byAssignee = groupBy === 'assignee';
  const groups = new Map<string | null, {
    label: string;
    statuses: Map<string, number>;
  }>();

  for (const bucket of buckets) {
    const assignee = bucket.assignee;
    const taskName = bucket.userTaskName?.trim() || 'Unnamed task';

    const key = byAssignee ? (assignee?.username ?? null) : taskName;
    const label = byAssignee
      ? assignee?.displayName?.trim() || assignee?.username || 'Not assigned'
      : taskName;

    const group = groups.get(key) ?? {
      label,
      statuses: new Map<string, number>(),
    };
    const status = this.statusName(bucket.slaStatus);

    group.statuses.set(status, (group.statuses.get(status) ?? 0) + bucket.count);
    groups.set(key, group);
  }

  const labelCounts = new Map<string, number>();

  for (const { label } of groups.values()) {
    labelCounts.set(label, (labelCounts.get(label) ?? 0) + 1);
  }

  return [...groups]
    .sort(([leftKey, left], [rightKey, right]) => {
      if (leftKey === null) return -1;
      if (rightKey === null) return 1;

      return (
        compareChartLabels(left.label, right.label) ||
        compareChartLabels(leftKey, rightKey)
      );
    })
    .map(([key, { label, statuses }]) => ({
      name: byAssignee && key !== null && (labelCounts.get(label) ?? 0) > 1
        ? `${label} (${key})`
        : label,
      series: this.orderedStatuses(statuses.keys())
        .map((status) => ({
          name: status,
          value: statuses.get(status) ?? 0,
        }))
        .filter((point) => point.value > 0),
    }));
}
