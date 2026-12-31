<section class="checks">

  <header class="checks__header">

    <h2>Checks and controls</h2>

    <span
      class="checks__progress"
      [class.is-complete]="completed === total"
    >
      {{ completed }}/{{ total }}
    </span>

  </header>

  <div class="checks__bar">
    <span
      class="checks__bar__fill"
      [style.width.%]="total ? (completed / total) * 100 : 0"
    ></span>
  </div>

  <form
    class="checks__form"
    [formGroup]="form()"
  >

    <fieldset class="checks__group">

      <div class="checks__field">

        <span class="checks__label">
          Investment profile update approved
        </span>

        <segmented-choice
          formControlName="investmentProfileApproved"
          [options]="yesNoNAOptions()"
        />

      </div>

      <div class="checks__field">

        <span class="checks__label">
          Deviation form received
        </span>

        <segmented-choice
          formControlName="deviationFormReceived"
          [options]="yesNoNAOptions()"
        />

      </div>

      <div class="checks__field">

        <span class="checks__label">
          Policy type approved
        </span>

        <segmented-choice
          formControlName="policyTypeApproved"
          [options]="yesNoNAOptions()"
        />

      </div>

      <div class="checks__field">

        <span class="checks__label">
          Indemnity letter signed?
        </span>

        <segmented-choice
          formControlName="indemnityLetterSigned"
          [options]="yesNoNAOptions()"
        />

      </div>

    </fieldset>

  </form>

</section>
      :host {
  display: block;
  width: 100%;
  min-width: 0;
}

.checks {
  border: 1px solid #ece7dd;
  border-radius: 8px;
  background: #fff;
  overflow: hidden;

  // ========================================
  // HEADER
  // ========================================

  &__header {
    display: flex;
    align-items: center;
    justify-content: space-between;

    gap: 0.5rem;
    padding: 0.5rem 0.85rem;

    background: linear-gradient(
      180deg,
      var(--ant-primary-1),
      var(--ant-primary-2)
    );

    border-bottom: 1px solid #ece7dd;

    h2 {
      margin: 0;

      font-size: 0.85rem;
      font-weight: 600;
      letter-spacing: 0.02em;

      color: var(--ant-primary-8);
    }
  }

  // ========================================
  // PROGRESS COUNTER
  // ========================================

  &__progress {
    flex-shrink: 0;

    padding: 0.05rem 0.4rem;
    border-radius: 10px;

    background: rgba(255, 255, 255, 0.75);
    color: var(--primary-brown);

    font-size: 0.7rem;
    font-weight: 700;

    &.is-complete {
      background: rgba(44, 193, 44, 0.16);
      color: #1f8a1f;
    }
  }

  // ========================================
  // PROGRESS BAR
  // ========================================

  &__bar {
    height: 3px;
    background: #f2efe9;

    &__fill {
      display: block;
      height: 100%;

      background: var(--primary-brown);

      transition: width 0.2s ease-in-out;
    }
  }

  // ========================================
  // FORM
  // ========================================

  &__form {
    display: flex;
    flex-direction: column;

    min-width: 0;
  }

  // ========================================
  // GROUP
  // ========================================

  &__group {
    all: unset;

    display: flex;
    flex-direction: column;

    min-width: 0;

    gap: 0.9rem;
    padding: 1rem 1.1rem;

    & + & {
      border-top: 1px solid #f2efe9;
    }

    legend {
      padding: 10px 0 0;

      font-size: 0.6rem;
      font-weight: 700;
      letter-spacing: 0.08em;
      text-transform: uppercase;

      color: #b0aca3;
    }
  }

  // ========================================
  // FIELD
  // ========================================

  &__field {
    display: flex;
    align-items: center;
    justify-content: space-between;

    gap: 0.75rem;
    min-width: 0;

    &--stacked {
      flex-direction: column;
      align-items: stretch;
      gap: 0.25rem;
    }

    > segmented-choice {
      flex-shrink: 0;
    }
  }

  // ========================================
  // LABEL
  // ========================================

  &__label {
    flex: 1;
    min-width: 0;

    font-size: 0.8rem;
    color: #4a4a4a;
    line-height: 1.3;
  }

  nz-select {
    width: 100%;
  }
}

.investment-profile__checks {
  flex: 0 0 40rem;

  min-width: 0;
  min-height: 0;

  padding-right: 1.75rem;
  margin-top: 1.5rem;

  box-sizing: border-box;

  overflow-y: auto;
  overflow-x: hidden;
}
