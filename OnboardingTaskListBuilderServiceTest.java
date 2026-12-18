readonly legendItems = [
  {
    name: 'With pending reason',
    summaryTitle: 'SLA WITH PENDING REASON',
    summaryDescription: '',
    color: '#a6a6a6',
  },
  {
    name: 'Breached',
    summaryTitle: 'SLA BREACHED',
    summaryDescription: 'Past due date',
    color: '#cc0000',
  },
  {
    name: 'At limit',
    summaryTitle: 'SLA AT LIMIT',
    summaryDescription: 'Approaching Limit (>80% elapsed)',
    color: '#f5b400',
  },
  {
    name: 'OK',
    summaryTitle: 'SLA OK',
    summaryDescription: 'On Track (< 80% elapsed)',
    color: '#219653',
  },
];

@for (item of legendItems; track item.name) {
  <div class="summary-row">
    <span
      class="status-line"
      [style.background-color]="item.color"
    ></span>

    <div class="summary-text">
      <span>{{ item.summaryTitle }}</span>
      <strong [style.color]="item.color">
        {{ metricCount(item.name) }}
      </strong>

      @if (item.summaryDescription) {
        <em>{{ item.summaryDescription }}</em>
      }
    </div>
  </div>
}
