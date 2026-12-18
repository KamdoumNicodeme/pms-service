// Dans la classe
readonly legendItems = [
  { name: 'With pending reason', color: '#a6a6a6' },
  { name: 'Breached', color: '#cc0000' },
  { name: 'At limit', color: '#f5b400' },
  { name: 'OK', color: '#219653' },
];

readonly chartColors = this.legendItems.map((item) => ({
  name: item.name,
  value: item.color,
}));

readonly totalTasks = computed(() =>
  this.overview().reduce((total, item) => total + item.value, 0),
);

metricCount(name: string): number {
  return this.overview().find((item) => item.name === name)?.value ?? 0;
}
