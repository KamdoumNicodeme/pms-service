<details class="sustainability-section" open>

  <summary class="section-header">
    Sustainability
  </summary>

  <div class="section-content" [formGroup]="form()">

    <!-- Sustainability preference -->
    <div class="preference-row">

      <div class="preference-information">

        <span class="field-label">
          Sustainability preference
        </span>

        <span class="current-value">
          Current: {{ currentPreference() ?? '-' }}
        </span>

      </div>

      <nz-radio-group
        formControlName="preference"
        nzButtonStyle="solid"
      >
        <label nz-radio-button nzValue="YES">
          Yes
        </label>

        <label nz-radio-button nzValue="NO">
          No
        </label>
      </nz-radio-group>

    </div>

    @if (
      form().controls.preference.touched &&
      form().controls.preference.invalid
    ) {
      <span class="error-message">
        Please select a sustainability preference.
      </span>
    }

    <div class="section-divider"></div>

    <!-- Sustainability percentages -->
    <div class="percentages-grid">

      <!-- Taxonomy-aligned investments -->
      <div class="percentage-field">

        <label for="taxonomyPercentage">
          Taxonomy-aligned investments (%)
        </label>

        <nz-input-number
          nzId="taxonomyPercentage"
          formControlName="taxonomyPercentage"
          [nzMin]="0"
          [nzMax]="100"
          [nzStep]="1"
          nzPlaceHolder="Enter percentage"
        />

        @if (
          form().controls.taxonomyPercentage.touched &&
          form().controls.taxonomyPercentage.invalid
        ) {
          <span class="error-message">
            Enter a valid percentage between 0 and 100.
          </span>
        }

      </div>

      <!-- Sustainable investments -->
      <div class="percentage-field">

        <label for="sustainablePercentage">
          Sustainable investments (%)
        </label>

        <nz-input-number
          nzId="sustainablePercentage"
          formControlName="sustainablePercentage"
          [nzMin]="0"
          [nzMax]="100"
          [nzStep]="1"
          nzPlaceHolder="Enter percentage"
        />

        @if (
          form().controls.sustainablePercentage.touched &&
          form().controls.sustainablePercentage.invalid
        ) {
          <span class="error-message">
            Enter a valid percentage between 0 and 100.
          </span>
        }

      </div>

      <!-- Principal adverse impacts -->
      <div class="percentage-field">

        <label for="paiPercentage">
          Principal adverse impacts (%)
        </label>

        <nz-input-number
          nzId="paiPercentage"
          formControlName="paiPercentage"
          [nzMin]="0"
          [nzMax]="100"
          [nzStep]="1"
          nzPlaceHolder="Enter percentage"
        />

        @if (
          form().controls.paiPercentage.touched &&
          form().controls.paiPercentage.invalid
        ) {
          <span class="error-message">
            Enter a valid percentage between 0 and 100.
          </span>
        }

      </div>

    </div>

  </div>

</details>

          :host {
  display: block;
  min-width: 0;
}

.sustainability-section {
  background: var(--ip-surface, #fff);
  border: 1px solid var(--ip-line, #e6dfd3);
  border-radius: var(--ip-radius, 6px);
  overflow: hidden;
}

// ==========================================
// SECTION HEADER
// ==========================================

.section-header {
  display: flex;
  align-items: center;
  gap: .625rem;

  padding: .875rem 1rem;

  background: var(--ip-band, #f0ebe2);
  color: var(--ip-heading, #785b2e);

  font-size: .875rem;
  font-weight: 600;

  cursor: pointer;
  user-select: none;
  list-style: none;

  transition: background-color 150ms ease;

  &::-webkit-details-marker {
    display: none;
  }

  &::before {
    content: '';

    width: 7px;
    height: 7px;

    border-right: 2px solid currentColor;
    border-bottom: 2px solid currentColor;

    transform: rotate(-45deg);
    transition: transform 150ms ease;
  }

  &:hover {
    background: #e9e3d8;
  }

  &:focus-visible {
    outline: 2px solid var(--ip-heading, #785b2e);
    outline-offset: -2px;
  }
}

.sustainability-section[open] {
  > .section-header::before {
    transform: rotate(45deg);
  }

  > .section-header {
    border-bottom: 1px solid var(--ip-line, #e6dfd3);
  }
}

// ==========================================
// SECTION CONTENT
// ==========================================

.section-content {
  padding: 1.25rem;
}

// ==========================================
// SUSTAINABILITY PREFERENCE
// ==========================================

.preference-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  flex-wrap: wrap;

  gap: 1rem;
}

.preference-information {
  display: flex;
  align-items: center;
  flex-wrap: wrap;

  gap: 1.25rem;
}

.field-label {
  color: var(--ip-text, #292722);
  font-size: .875rem;
  font-weight: 500;
}

.current-value {
  display: inline-flex;
  align-items: center;

  padding: .375rem .625rem;

  background: var(--ip-background, #faf8f4);
  border: 1px solid var(--ip-line, #e6dfd3);
  border-radius: 4px;

  color: var(--ip-muted, #716d65);
  font-size: .8125rem;
}

nz-radio-group {
  flex-shrink: 0;
}

// ==========================================
// DIVIDER
// ==========================================

.section-divider {
  height: 1px;
  margin: 1.25rem 0;

  background: var(--ip-line, #e6dfd3);
}

// ==========================================
// PERCENTAGES
// ==========================================

.percentages-grid {
  display: grid;

  grid-template-columns: repeat(3, minmax(0, 1fr));

  align-items: start;
  gap: 1.25rem;
}

.percentage-field {
  display: flex;
  flex-direction: column;

  min-width: 0;
  gap: .5rem;

  label {
    color: var(--ip-text, #292722);
    font-size: .8125rem;
    font-weight: 500;
    line-height: 1.5;
  }

  nz-input-number {
    width: 100%;
    min-width: 0;

    border-radius: 4px;

    transition: border-color 150ms ease;

    &.ng-invalid.ng-touched {
      border-color: #b42318;
    }
  }
}

// ==========================================
// VALIDATION
// ==========================================

.error-message {
  display: block;

  margin-top: .25rem;

  color: #b42318;
  font-size: .75rem;
  line-height: 1.4;
}

// ==========================================
// RESPONSIVE
// ==========================================

@media (max-width: 1100px) {
  .percentages-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

@media (max-width: 700px) {
  .section-content {
    padding: 1rem;
  }

  .percentages-grid {
    grid-template-columns: minmax(0, 1fr);
    gap: 1rem;
  }

  .preference-row {
    align-items: flex-start;
    flex-direction: column;
  }

  .preference-information {
    align-items: flex-start;
    flex-direction: column;
    gap: .5rem;
  }
}
