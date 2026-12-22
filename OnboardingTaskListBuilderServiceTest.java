template: `
  <div class="result">
    <div class="result__value">
      @if (kind() === 'checkbox') {
        <label
          nz-checkbox
          [nzChecked]="resolution().value === 'true'"
          nzDisabled
        ></label>
      } @else if (isDropped()) {
        <span class="result__dropped">Not retained</span>
      } @else if (isEmpty()) {
        <span class="result__empty">–</span>
      } @else if (editable() && openValueClick()) {
        <button
          type="button"
          class="result__text result__value-trigger"
          [title]="displayValue()!"
          [attr.aria-expanded]="expanded()"
          (click)="$event.stopPropagation(); edit.emit()"
        >
          {{ displayValue() }}
        </button>
      } @else {
        <span class="result__text" [title]="displayValue()!">
          {{ displayValue() }}
        </span>
      }
    </div>

    @if (editable()) {
      <div class="result__actions">
        <button
          type="button"
          class="result__action"
          [class.result__action--open]="expanded()"
          [attr.aria-expanded]="expanded()"
          nz-tooltip
          nzTooltipTitle="Change the retained value"
          (click)="edit.emit()"
        >
          @if (readOnly()) {
            <nz-icon [nzType]="expanded() ? 'up' : 'down'" />
          } @else {
            <nz-icon [nzType]="expanded() ? 'up' : 'edit'" />
          }
        </button>
      </div>
    }

    @if (pending() && editable()) {
      <span
        class="result__pending"
        nz-tooltip
        nzTooltipTitle="Waiting for your review"
      ></span>
    }
  </div>
`,
