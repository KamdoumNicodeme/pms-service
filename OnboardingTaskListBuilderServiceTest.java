:host {
  display: block;
  min-width: 0;
}

.checks {
  border: 1px solid var(--ip-line);
  border-radius: var(--ip-radius);

  background: var(--ip-surface);
  overflow: hidden;
}

.checks-header {
  padding: 1rem;

  background: var(--ip-band);
  border-bottom: 1px solid var(--ip-line);
}

.checks-title {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: .75rem;

  h3 {
    margin: 0;

    color: var(--ip-text);
    font-size: .9375rem;
    font-weight: 600;
  }
}

.checks-counter {
  color: var(--ip-heading);
  font-size: .8125rem;
  font-weight: 600;
}

.checks-content {
  display: flex;
  flex-direction: column;
}

.check-item {
  display: flex;
  flex-direction: column;
  gap: .625rem;

  padding: 1rem;

  border-bottom: 1px solid var(--ip-line);

  &:last-child {
    border-bottom: 0;
  }

  &:hover {
    background: var(--ip-background);
  }

  label {
    color: var(--ip-text);
    font-size: .8125rem;
    font-weight: 500;
    line-height: 1.5;
  }

  nz-select {
    width: 100%;
    min-width: 0;
  }
}

.checks-progress {
  height: 5px;
  margin-top: .75rem;

  background: var(--ip-line);
  border-radius: 10px;
  overflow: hidden;

  &-value {
    height: 100%;
    background: var(--ip-heading);
    border-radius: inherit;

    transition: width 200ms ease;
  }
}
