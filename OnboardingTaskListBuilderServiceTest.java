:host {
  --ip-heading: #785b2e;
  --ip-band: #f0ebe2;
  --ip-band-hover: #eae3d7;
  --ip-line: #e6dfd3;
  --ip-muted: #716d65;
  --ip-background: #f8f8f7;
  --ip-surface: #fff;
  --ip-text: #292722;
  --ip-radius: 6px;

  display: block;
  width: 100%;
  min-width: 0;

  color: var(--ip-text);
  font: inherit;
}

.investment-profile {
  padding: 1rem;
  padding-inline-end: 3.25rem;

  box-sizing: border-box;
  min-width: 0;
}

.workspace {
  display: grid;

  grid-template-columns:
    minmax(0, 1fr)
    minmax(280px, 320px);

  align-items: start;
  gap: 1.25rem;
}

.workspace-content {
  min-width: 0;
}

.workspace-checks {
  min-width: 0;
  position: sticky;
  top: 1rem;
}

.sections {
  display: flex;
  flex-direction: column;
  gap: 1rem;

  padding-block: .5rem;

  > * {
    display: block;
    min-width: 0;
  }
}

.feedback {
  margin: 0 0 1rem;
  padding: .75rem 1rem;

  border: 1px solid var(--ip-line);
  border-inline-start: 3px solid var(--ip-heading);
  border-radius: var(--ip-radius);

  background: var(--ip-band);
  color: var(--ip-heading);

  font-size: .875rem;
}

@media (max-width: 1200px) {
  .workspace {
    grid-template-columns: minmax(0, 1fr) 280px;
    gap: 1rem;
  }
}

@media (max-width: 1000px) {
  .workspace {
    grid-template-columns: minmax(0, 1fr);
  }

  .workspace-checks {
    position: static;
  }
}

@media (max-width: 600px) {
  .investment-profile {
    padding: .75rem;
    padding-inline-end: 3rem;
  }

  .sections {
    gap: .75rem;
  }
}
