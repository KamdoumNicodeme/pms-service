<span class="row__stripe" [nz-tooltip]="statusText()"></span>

@if (!conflictResolved()) {
  @if (chipLabel(); as chip) {
    <span class="row__chip" [attr.data-status]="row().status">
      <nz-icon [nzType]="chipIcon()" />
      {{ chip }}
    </span>
  }
}

@if (row().showLabel !== false) {
  <span class="row__name" [title]="row().label">
    {{ row().label }}
  </span>
}

@if (conflictResolved()) {
  <nz-icon
    class="row__resolved-check"
    nzType="check"
    nzTheme="outline"
    nz-tooltip
    nzTooltipTitle="Conflict resolved"
  />
}

@if (note(); as note) {
  <!-- Ton code actuel pour note -->
}
