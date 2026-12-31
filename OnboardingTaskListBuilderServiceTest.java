@use '../investment-section' as shared;

@include shared.section;

.profile-layout {
  display: grid;

  grid-template-columns:
    minmax(0, 2fr)
    minmax(220px, 1fr);

  align-items: start;
  gap: 1.25rem;
}

.comparison {
  min-width: 0;
  overflow-x: auto;
}

.comparison-table {
  width: 100%;
  border-collapse: collapse;
  table-layout: fixed;

  th,
  td {
    padding: .75rem .5rem;

    text-align: left;
    vertical-align: middle;

    border-bottom: 1px solid var(--ip-line);

    overflow-wrap: anywhere;
  }

  th {
    color: var(--ip-muted);
    font-size: .75rem;
    font-weight: 500;
  }

  td {
    font-size: .8125rem;
  }

  th:first-child {
    width: 40%;
  }

  th:nth-child(2) {
    width: 25%;
  }

  th:nth-child(3) {
    width: 35%;
  }

  tbody tr:last-child td {
    border-bottom: 0;
  }

  tbody tr:hover {
    background: var(--ip-background);
  }

  nz-select,
  nz-date-picker,
  input:not([type='checkbox']) {
    width: 100%;
    max-width: 100%;
  }
}

.specialised-forms {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.form-card {
  display: flex;
  flex-direction: column;
  gap: .625rem;

  padding: 1rem;

  border: 1px solid var(--ip-line);
  border-radius: var(--ip-radius);

  background: var(--ip-background);

  p {
    margin: 0;
    font-size: .8125rem;
  }

  strong {
    color: var(--ip-text);
  }
}

@media (max-width: 1500px) {
  .profile-layout {
    grid-template-columns: minmax(0, 1fr);
  }

  .specialised-forms {
    display: grid;
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

@media (max-width: 600px) {
  .specialised-forms {
    grid-template-columns: 1fr;
  }

  .comparison-table {
    min-width: 480px;
  }
}
