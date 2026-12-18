<section class="team-dashboard">
  @if (loading()) {
    <p>Loading team metrics…</p>
  } @else if (error()) {
    <p>Unable to load team metrics.</p>
    <button type="button" (click)="refresh()">Retry</button>
  } @else {
    <section class="overview">
      <h2>Global overview</h2>

      @if (overview().length > 0) {
        <div class="pie-chart">
          <ngx-charts-pie-chart
            [results]="overview()"
            [customColors]="chartColors"
            [legend]="true"
            [labels]="false"
          />
        </div>
      } @else {
        <p>No team tasks to display.</p>
      }
    </section>

    <section>
      <h2>Team tasks</h2>

      @if (byAssignee().length > 0) {
        <div class="bar-chart">
          <ngx-charts-bar-horizontal-stacked
            [results]="byAssignee()"
            [customColors]="chartColors"
            [legend]="true"
            [xAxis]="true"
            [yAxis]="true"
            [showXAxisLabel]="false"
            [showYAxisLabel]="false"
          />
        </div>
      } @else {
        <p>No tasks by assignee to display.</p>
      }
    </section>

    <section>
      <h2>Tasks overview</h2>

      @if (byTaskName().length > 0) {
        <div class="bar-chart">
          <ngx-charts-bar-horizontal-stacked
            [results]="byTaskName()"
            [customColors]="chartColors"
            [legend]="true"
            [xAxis]="true"
            [yAxis]="true"
            [showXAxisLabel]="false"
            [showYAxisLabel]="false"
          />
        </div>
      } @else {
        <p>No tasks by name to display.</p>
      }
    </section>
  }
</section>
