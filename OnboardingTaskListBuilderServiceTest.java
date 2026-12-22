private toStacked(
  buckets: SlaMetricsBucket[],
  groupBy: 'assignee' | 'userTaskName',
): StackedPoint[] {
  const groups = new Map<string, Map<string, number>>();
  const unassignedLabel = 'Not assigned';
  const fallbackLabel = groupBy === 'assignee' ? unassignedLabel : 'Unnamed task';

  for (const bucket of buckets) {
    const name = bucket[groupBy]?.trim() || fallbackLabel;
    const status = this.statusName(bucket.slaStatus);
    const statuses = groups.get(name) ?? new Map<string, number>();

    statuses.set(status, (statuses.get(status) ?? 0) + bucket.count);
    groups.set(name, statuses);
  }

  return [...groups]
    .sort(([leftName], [rightName]) => {
      if (groupBy === 'assignee') {
        if (leftName === unassignedLabel && rightName !== unassignedLabel) {
          return -1;
        }

        if (rightName === unassignedLabel && leftName !== unassignedLabel) {
          return 1;
        }
      }

      return compareChartLabels(leftName, rightName);
    })
    .map(([name, statuses]) => ({
      name,
      series: this.orderedStatuses(statuses.keys())
        .map((status) => ({
          name: status,
          value: statuses.get(status) ?? 0,
        }))
        .filter((point) => point.value > 0),
    }));
}
