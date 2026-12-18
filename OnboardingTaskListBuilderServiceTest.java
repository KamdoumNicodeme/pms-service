<section class="my-dashboard">
  @if (loading()) {
    <p>Loading my task metrics…</p>
  } @else if (error()) {
    <p>Unable to load my task metrics.</p>
    <button type="button" (click)="refresh()">Retry</button>
  } @else {
    <section>
      <h2>Global overview</h2>

      @if (overview().length > 0) {
        <div class="overview-content">
          <div class="pie-chart">
            <ngx-charts-pie-chart
              [results]="overview()"
              [customColors]="chartColors"
              [legend]="false"
              [labels]="false"
            />
          </div>

          <div class="summary">
            <div class="summary-total">
              <span>MY TASKS</span>
              <strong>{{ totalTasks() }}</strong>
            </div>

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
          </div>
        </div>
      } @else {
        <p>No tasks to display.</p>
      }
    </section>

    <section>
      <h2>My tasks</h2>

      @if (byTaskName().length > 0) {
        <div class="bar-chart">
          <ngx-charts-bar-horizontal-stacked
            [results]="byTaskName()"
            [customColors]="chartColors"
            [legend]="false"
            [xAxis]="true"
            [yAxis]="true"
          />
        </div>

        <div class="chart-legend">
          @for (item of legendItems; track item.name) {
            <span class="legend-item">
              <span
                class="legend-color"
                [style.background-color]="item.color"
              ></span>
              {{ item.name }}
            </span>
          }
        </div>
      } @else {
        <p>No tasks by name to display.</p>
      }
    </section>
  }
</section>




                    .my-dashboard {
  display: grid;
  gap: 2rem;
  padding: 1.5rem;
}

h2 {
  margin: 0 0 1rem;
  font-size: 1.125rem;
}

.overview-content {
  display: grid;
  grid-template-columns: minmax(240px, 360px) minmax(220px, 280px);
  align-items: center;
  gap: 1.5rem;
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
}

ngx-charts-pie-chart,
ngx-charts-bar-horizontal-stacked {
  display: block;
  width: 100%;
  height: 100%;
}

@media (max-width: 700px) {
  .overview-content {
    grid-template-columns: 1fr;
  }
}
