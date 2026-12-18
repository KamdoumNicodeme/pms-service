<section class="my-dashboard">
  @if (loading()) {
    <p>Loading my task metrics…</p>
  } @else if (error()) {
    <div class="error-state">
      <p>Unable to load my task metrics.</p>
      <button type="button" (click)="refresh()">Retry</button>
    </div>
  } @else {
    <div class="top-grid">
      <section class="global-overview">
        <h2>Global overview</h2>

        @if (overview().length > 0) {
          <div class="overview-content">
            <div class="pie-chart">
              <ngx-charts-pie-chart
                [results]="overview()"
                [customColors]="chartColors"
                [legend]="false"
                [labels]="false"
              ></ngx-charts-pie-chart>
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

      <section class="not-assigned-area">
        <h2>Not assigned</h2>
      </section>
    </div>

    <section class="tasks-section">
      <h2>My tasks</h2>

      @if (byTaskName().length > 0) {
        <div class="bar-chart" [style.height.px]="barHeight()">
          <ngx-charts-bar-horizontal-stacked
            [results]="byTaskName()"
            [customColors]="chartColors"
            [legend]="false"
            [xAxis]="true"
            [yAxis]="true"
          ></ngx-charts-bar-horizontal-stacked>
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
