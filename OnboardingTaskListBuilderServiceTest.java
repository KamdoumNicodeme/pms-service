:host {
  --ip-heading: var(--ant-primary-7, #785b2e);
  --ip-band: var(--ant-primary-1, #f0ebe2);
  --ip-line: #e6dfd3;
  --ip-muted: #716d65;
  --ip-text: #292722;
  --ip-surface: #fff;
  --ip-background: #faf8f4;
  --ip-radius: 6px;

  display: flex;
  flex-direction: column;

  flex: 1;
  width: 100%;
  height: 100%;

  min-width: 0;
  min-height: 0;

  overflow: hidden;
  color: var(--ip-text);
}

// ==========================================
// ROOT CONTAINER
// ==========================================

.investment-profile {
  display: flex;
  flex-direction: column;

  flex: 1;

  width: 100%;
  height: 100%;

  min-width: 0;
  min-height: 0;

  overflow: hidden;
}

// ==========================================
// MAIN LAYOUT
// ==========================================

.investment-profile__layout {
  display: flex;

  flex: 1;

  width: 100%;
  height: 100%;

  min-width: 0;
  min-height: 0;

  gap: 1rem;

  overflow: hidden;
}

// ==========================================
// MAIN CONTENT
// ==========================================

.investment-profile__main {
  display: flex;
  flex-direction: column;

  flex: 1;

  min-width: 0;
  min-height: 0;

  overflow: hidden;
}

// ==========================================
// MAIN TABS
// ==========================================

.investment-profile__tabs {
  display: flex;
  flex-direction: column;

  flex: 1;

  min-width: 0;
  min-height: 0;

  overflow: hidden;
}

// ==========================================
// NG-ZORRO TAB INTERNALS
// ==========================================

:host ::ng-deep {
  .investment-profile__tabs {
    > .ant-tabs-content-holder {
      flex: 1;
      min-height: 0;

      overflow: hidden;

      > .ant-tabs-content {
        height: 100%;
        min-height: 0;

        > .ant-tabs-tabpane-active {
          display: flex;
          flex-direction: column;

          flex: 1;

          height: 100%;
          min-height: 0;

          overflow: hidden;
        }
      }
    }
  }
}

// ==========================================
// SCROLLABLE REVIEW CONTENT
// ==========================================

.investment-profile__scroll-content {
  display: flex;
  flex-direction: column;

  flex: 1;

  min-width: 0;
  min-height: 0;

  gap: 1rem;

  padding-right: .5rem;
  padding-bottom: 1rem;

  overflow-y: auto;
  overflow-x: hidden;

  > * {
    flex-shrink: 0;
    min-width: 0;
  }
}

// ==========================================
// CHECKS AND CONTROLS
// ==========================================

.investment-profile__checks {
  flex: 0 0 26%;

  min-width: 18rem;
  min-height: 0;

  padding-right: 1.75rem;
  margin-top: 1.5rem;

  overflow-y: auto;
  overflow-x: hidden;
}

// ==========================================
// DOCUMENTS
// ==========================================

.documents-tab-content {
  display: flex;
  flex-direction: column;

  flex: 1;

  width: 100%;

  min-width: 0;
  min-height: 0;

  padding-top: 1rem;

  overflow: hidden;

  > documents {
    display: block;

    flex: 1;

    min-width: 0;
    min-height: 0;
  }
}

// ==========================================
// FEEDBACK
// ==========================================

.feedback {
  flex-shrink: 0;

  margin: 0 0 .75rem;

  color: var(--ip-heading);
  font-size: .875rem;
}

// ==========================================
// RESPONSIVE
// ==========================================

@media (max-width: 900px) {
  .investment-profile__layout {
    flex-direction: column;
    overflow-y: auto;
  }

  .investment-profile__main {
    flex: 1 0 28rem;
  }

  .investment-profile__checks {
    flex: 0 0 auto;

    width: 100%;
    min-width: 0;

    padding-right: 0;
    margin-top: 0;

    overflow: visible;
  }
}
