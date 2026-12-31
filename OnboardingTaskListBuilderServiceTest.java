<section class="checks" [formGroup]="form()">

  <header class="checks-header">

    <div class="checks-title">

      <h3>Checks and controls</h3>

      <span class="checks-counter">
        {{ completedChecks() }}/4
      </span>

    </div>

    <div
      class="checks-progress"
      role="progressbar"
      aria-label="Completed checks"
      [attr.aria-valuenow]="completedChecks()"
      [attr.aria-valuemin]="0"
      [attr.aria-valuemax]="4"
    >
      <div
        class="checks-progress-value"
        [style.width.%]="completedChecks() * 25"
      ></div>
    </div>

  </header>

  <div class="checks-content">

    <!-- Investment profile update approved -->
    <div class="check-item">

      <label>
        Investment profile update approved
      </label>

      <nz-select
        formControlName="investmentProfileApproved"
        nzPlaceHolder="Select"
        nzAllowClear
      >
        <nz-option nzValue="YES" nzLabel="Yes" />
        <nz-option nzValue="NO" nzLabel="No" />
      </nz-select>

      @if (
        form().controls.investmentProfileApproved.touched &&
        form().controls.investmentProfileApproved.invalid
      ) {
        <span class="error-message">
          Please select a value.
        </span>
      }

    </div>

    <!-- Deviation form received -->
    <div class="check-item">

      <label>
        Deviation form received
      </label>

      <nz-select
        formControlName="deviationFormReceived"
        nzPlaceHolder="Select"
        nzAllowClear
      >
        <nz-option nzValue="YES" nzLabel="Yes" />
        <nz-option nzValue="NO" nzLabel="No" />
      </nz-select>

      @if (
        form().controls.deviationFormReceived.touched &&
        form().controls.deviationFormReceived.invalid
      ) {
        <span class="error-message">
          Please select a value.
        </span>
      }

    </div>

    <!-- Policy type approved -->
    <div class="check-item">

      <label>
        Policy type approved
      </label>

      <nz-select
        formControlName="policyTypeApproved"
        nzPlaceHolder="Select"
        nzAllowClear
      >
        <nz-option nzValue="YES" nzLabel="Yes" />
        <nz-option nzValue="NO" nzLabel="No" />
      </nz-select>

      @if (
        form().controls.policyTypeApproved.touched &&
        form().controls.policyTypeApproved.invalid
      ) {
        <span class="error-message">
          Please select a value.
        </span>
      }

    </div>

    <!-- Indemnity letter signed -->
    <div class="check-item">

      <label>
        Indemnity letter signed?
      </label>

      <nz-select
        formControlName="indemnityLetterSigned"
        nzPlaceHolder="Select"
        nzAllowClear
      >
        <nz-option nzValue="YES" nzLabel="Yes" />
        <nz-option nzValue="NO" nzLabel="No" />
      </nz-select>

      @if (
        form().controls.indemnityLetterSigned.touched &&
        form().controls.indemnityLetterSigned.invalid
      ) {
        <span class="error-message">
          Please select a value.
        </span>
      }

    </div>

  </div>

</section>
