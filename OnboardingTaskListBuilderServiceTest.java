<section class="investment-profile">
  @if (message()) {
    <p class="feedback" role="status">
      {{ message() }}
    </p>
  }

  <div class="workspace">
    <main>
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
          <documents
            [readOnly]="readOnly()"
            [documents]="caseDocuments()"
            [getDocumentConfigType]="getDocumentConfigType()"
            [getDocumentMetadata]="getDocumentMetadata()"
            [documentSaved]="documentSaved()"
            [documentEdited]="documentEdited()"
            (downloadDocument)="onDocumentDownloaded($event)"
            (rejectDocument)="onDocumentRejected($event)"
            (validateDocument)="onDocumentValidated($event)"
            (editDocument)="onEditDocument($event)"
            (removeDocument)="onDocumentRemoved($event)"
            (uploadDocument)="onUploadDocument($event)"
          />
        </nz-tab>
      </nz-tabset>
    </main>

    <aside aria-label="Task checks">
      <app-investment-check
        [form]="form.controls.checks"
      />
    </aside>
  </div>
</section>
