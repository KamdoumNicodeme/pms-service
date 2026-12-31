@use '../investment-section' as shared;

@include shared.section;

.fund {
  display: grid;

  grid-template-columns:
    minmax(0, 1.5fr)
    minmax(0, 1fr);

  align-items: start;
  gap: 1.5rem;

  padding-block: .75rem;
}

.fund-information {
  display: grid;

  grid-template-columns:
    minmax(0, 1.5fr)
    minmax(0, 1fr);

  align-items: start;

  gap: 1rem;
  margin: 0;

  dt {
    color: var(--ip-muted);
    font-size: .8125rem;
    font-weight: 500;
  }

  dd {
    margin: 0;

    color: var(--ip-text);
    font-size: .875rem;
    font-weight: 500;

    overflow-wrap: anywhere;
  }
}

.policy-risk {
  display: flex;
  flex-direction: column;
  gap: .75rem;

  padding: 1rem;

  background: var(--ip-background);
  border: 1px solid var(--ip-line);
  border-radius: var(--ip-radius);

  &-label {
    color: var(--ip-muted);
    font-size: .8125rem;
  }

  &-value {
    color: var(--ip-heading);
    font-size: 1.125rem;
    font-weight: 600;
  }
}

.empty-state {
  margin: 0;
  padding: 1.5rem;

  text-align: center;
  color: var(--ip-muted);
}

@media (max-width: 1200px) {
  .fund {
    grid-template-columns: 1fr;
    gap: 1rem;
  }
}

@media (max-width: 600px) {
  .fund-information {
    grid-template-columns: 1fr;
    gap: .375rem;

    dd {
      margin-bottom: .75rem;
    }
  }
}
