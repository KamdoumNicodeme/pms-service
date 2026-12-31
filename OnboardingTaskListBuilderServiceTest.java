<div class="investment-profile__layout">

  <nz-splitter
    class="investment-splitter"
    nzLayout="horizontal"
  >

    <!-- LEFT: Investment Profile -->
    <nz-splitter-panel
      nzDefaultSize="70%"
      nzMin="40%"
      [nzResizable]="true"
      [nzCollapsible]="true"
    >
      <main class="investment-profile__main">

        <nz-tabset
          [nzSelectedIndex]="tabIndex()"
          (nzSelectedIndexChange)="tabIndex.set($event)"
        >

          <nz-tab nzTitle="Investment Profile Review">

            <div class="sections">

              <app-investment-review
                [funds]="data.funds"
              />

              <app-profile-details
                [current]="data.current"
                [form]="form.controls.profile"
                (openDocuments)="tabIndex.set(1)"
              />

              <app-investment-sustainability
                [currentPreference]="data.current.sustainability"
                [form]="form.controls.sustainability"
              />

            </div>

          </nz-tab>

          <nz-tab nzTitle="Document">
            <!-- Conserve ici ton composant documents
                 avec tous ses bindings existants -->
          </nz-tab>

        </nz-tabset>

      </main>
    </nz-splitter-panel>

    <!-- RIGHT: Checks and controls -->
    <nz-splitter-panel
      nzDefaultSize="30%"
      nzMin="20%"
      [nzResizable]="true"
      [nzCollapsible]="true"
    >

      <aside class="investment-profile__checks">
        <app-investment-check
          [form]="form.controls.checks"
        />
      </aside>

    </nz-splitter-panel>

  </nz-splitter>

</div>

  .investment-profile {
  &__layout {
    width: 100%;
    height: calc(100vh - 200px);
    min-height: 450px;
    min-width: 0;
    overflow: hidden;
  }

  &__main {
    height: 100%;
    min-height: 0;
    min-width: 0;
    overflow-y: auto;
    overflow-x: hidden;
    padding-right: 10px;
  }

  &__checks {
    height: 100%;
    min-height: 0;
    min-width: 0;
    overflow-y: auto;
    padding: 1rem;
  }
}

.investment-splitter {
  width: 100%;
  height: 100%;
  min-height: 0;

  ::ng-deep .ant-splitter-panel {
    min-width: 0;
    min-height: 0;
    overflow: hidden;
  }
}

.sections {
  display: grid;
  gap: 1rem;
}

@media (max-width: 900px) {
  .investment-profile__checks {
    padding: 0.5rem;
  }
}
