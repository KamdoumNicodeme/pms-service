:host {
  display: block;
  min-width: 0;
}

.my-dashboard {
  display: grid;
  gap: 2rem;
  padding: 1.5rem;
}

h2 {
  margin: 0 0 1rem;
  font-size: 1.125rem;
}

.error-state {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.top-grid {
  display: grid;
  grid-template-columns: minmax(0, 1.2fr) minmax(0, 1fr);
  gap: 2rem;
  min-height: 340px;
}

.global-overview,
.not-assigned-area,
.tasks-section {
  min-width: 0;
}

.overview-content {
  display: grid;
  grid-template-columns: minmax(240px, 1fr) minmax(260px, 280px);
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
  gap: 0.75rem;
  padding: 0.5rem 0.75rem;
  border-bottom: 1px solid #d5c5a5;
}

.summary-total {
  justify-content: space-between;
  align-items: center;
}

.summary-row:last-child {
  border-bottom: 0;
}

.status-line {
  width: 5px;
  flex: none;
}

.summary-text {
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.summary-text em {
  font-size: 0.8rem;
}

.not-assigned-area {
  min-height: 300px;
}

.bar-chart,
.chart-legend {
  width: 100%;
  max-width: 1400px;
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
  .top-grid {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 700px) {
  .overview-content {
    grid-template-columns: 1fr;
  }
}
