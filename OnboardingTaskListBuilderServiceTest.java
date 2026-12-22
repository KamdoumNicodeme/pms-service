private toStacked(buckets: SlaMetricsBucket[]): StackedPoint[] {
  const groups = new Map<string, Map<string, number>>();

  for (const bucket of buckets) {
    const name = bucket.userTaskName?.trim() || 'Unnamed task';
    const status = this.statusName(bucket.slaStatus);
    const statuses = groups.get(name) ?? new Map<string, number>();

    statuses.set(status, (statuses.get(status) ?? 0) + bucket.count);
    groups.set(name, statuses);
  }

  return [...groups]
    .sort(([leftName], [rightName]) =>
      compareChartLabels(leftName, rightName),
    )
    .map(([name, statuses]) => ({
      name,
      series: this.orderedStatuses(statuses.keys())
        .map((status) => ({
          name: status,
          value: statuses.get(status) ?? 0,
        }))
        .filter((item) => item.value > 0),
    }));
}
