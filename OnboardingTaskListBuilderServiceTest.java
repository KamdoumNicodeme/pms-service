.team-dashboard {
  display: grid;
  gap: 2rem;
  padding: 1.5rem;
}

h2 {
  margin: 0 0 1rem;
  font-size: 1.125rem;
}

.top-grid {
  display: grid;
  grid-template-columns: minmax(0, 1.2fr) minmax(0, 1fr);
  gap: 2rem;
  min-height: 340px;
}

.global-overview,
.not-assigned-area,
.chart-section {
  min-width: 0;
}

.overview-content {
  display: grid;
  grid-template-columns: minmax(240px, 1fr) minmax(220px, 280px);
  align-items: center;
  gap: 1rem;
}

.pie-chart {
  height: 280px;
  min-width: 0;
}

.summary {
  border: 1px solid #d5c5a5;
}

.summary-total,
.summary-row {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  min-height: 42px;
  padding: 0.5rem 0.75rem;
  border-bottom: 1px solid #d5c5a5;
}

.summary-total {
  justify-content: space-between;
}

.summary-row:last-child {
  border-bottom: 0;
}

.summary-row strong {
  margin-left: auto;
}

.status-line {
  align-self: stretch;
  width: 5px;
  flex: none;
}

.not-assigned-area {
  min-height: 300px;
}

.bar-chart {
  width: 100%;
  height: 360px;
}

.chart-legend {
  display: flex;
  justify-content: center;
  flex-wrap: wrap;
  gap: 1rem;
  margin-top: 0.75rem;
}

.legend-item {
  display: inline-flex;
  align-items: center;
  gap: 0.4rem;
}

.legend-color {
  width: 11px;
  height: 11px;
  flex: none;
}

ngx-charts-pie-chart,
ngx-charts-bar-horizontal-stacked {
  display: block;
  width: 100%;
  height: 100%;
}

@media (max-width: 900px) {
  .top-grid,
  .overview-content {
    grid-template-columns: 1fr;
  }
}
