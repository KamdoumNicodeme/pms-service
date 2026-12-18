<section class="team-dashboard">
  @if (loading()) {
    <p>Loading team metrics…</p>
  } @else if (error()) {
    <p>Unable to load team metrics.</p>
    <button type="button" (click)="refresh()">Retry</button>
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
              />
            </div>

            <div class="summary">
              <div class="summary-total">
                <span>TEAM TASKS</span>
                <strong>{{ totalTasks() }}</strong>
              </div>

              @for (item of legendItems; track item.name) {
                <div class="summary-row">
                  <span
                    class="status-line"
                    [style.background-color]="item.color"
                  ></span>
                  <span>{{ item.name }}</span>
                  <strong>{{ metricCount(item.name) }}</strong>
                </div>
              }
            </div>
          </div>
        } @else {
          <p>No team tasks to display.</p>
        }
      </section>

      <!-- Emplacement réservé : le tableau appartient à l'autre ticket. -->
      <section class="not-assigned-area">
        <h2>Not assigned</h2>
      </section>
    </div>

    <section class="chart-section">
      <h2>Team tasks</h2>

      @if (byAssignee().length > 0) {
        <div class="bar-chart">
          <ngx-charts-bar-horizontal-stacked
            [results]="byAssignee()"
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
        <p>No tasks by assignee to display.</p>
      }
    </section>

    <section class="chart-section">
      <h2>Tasks overview</h2>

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
