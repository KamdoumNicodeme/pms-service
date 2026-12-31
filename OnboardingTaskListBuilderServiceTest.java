<section class="investment-profile">

  @if (message()) {
    <p class="feedback" role="status">
      {{ message() }}
    </p>
  }

  <div class="investment-profile__layout">

    <main class="investment-profile__main">

      <nz-tabset
        class="investment-profile__tabs"
        [nzSelectedIndex]="tabIndex()"
        (nzSelectedIndexChange)="tabIndex.set($event)"
      >

        <!-- INVESTMENT PROFILE REVIEW -->

        <nz-tab nzTitle="Investment Profile Review">

          <div class="investment-profile__scroll-content">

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

        <!-- DOCUMENTS -->

        <nz-tab nzTitle="Document">

          <div class="documents-tab-content">

            <documents
              (downloadDocument)="onDocumentDownloaded($event)"
              [readOnly]="readOnly()"
              (rejectDocument)="onDocumentRejected($event)"
              (validateDocument)="onDocumentValidated($event)"
              [documents]="caseDocuments()"
              (editDocument)="onEditDocument($event)"
              (removeDocument)="onDocumentRemoved($event)"
              [getDocumentConfigType]="getDocumentConfigType()"
              [getDocumentMetadata]="getDocumentMetadata()"
              [documentSaved]="documentSaved()"
              [documentEdited]="documentEdited()"
              (uploadDocument)="onUploadDocument($event)"
            />

          </div>

        </nz-tab>

      </nz-tabset>

    </main>

    <!-- CHECKS AND CONTROLS -->

    <aside
      class="investment-profile__checks"
      aria-label="Task checks"
    >

      <app-investment-check
        [form]="form.controls.checks"
      />

    </aside>

  </div>

</section>
