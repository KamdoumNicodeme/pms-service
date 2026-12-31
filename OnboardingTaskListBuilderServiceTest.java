<header class="checks__header">
  <h2>Checks and controls</h2>

  <span
    class="checks__progress"
    [class.is-complete]="isComplete()"
  >
    {{ completed() }}/{{ total }}
  </span>
</header>

<div class="checks__bar">
  <span
    class="checks__bar__fill"
    [style.width.%]="progress()"
  ></span>
</div>
