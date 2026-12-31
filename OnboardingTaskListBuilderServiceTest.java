export class InvestmentProfile implements TaskManagement {
  private readonly caseService = inject(CasesService);

  readonly #modalService = inject(NzModalService);

  readonly #rejectionModalService = inject(
    RejectionModalService
  );

  readonly #completionConfirmationModalService = inject(
    CompletionConfirmationModalService
  );

  // ==================================================
  // TASK INPUTS
  // ==================================================

  readonly currentTask = input.required<ITaskDetails>();
  readonly currentCase = input.required<ICaseDetails>();
  readonly readOnly = input<boolean>(false);

  // ==================================================
  // DOCUMENT INPUTS
  // ==================================================

  protected readonly saving = signal(false);
  protected readonly documentSaved = signal(0);
  protected readonly documentEdited = signal(0);

  readonly uploadDocument = input.required<
    (request: UploadDocumentRequest) =>
      Observable<IDocumentAttachInformation>
  >();

  readonly validateDocument = input.required<
    (documentId: string) => Observable<void>
  >();

  readonly rejectDocument = input.required<
    (documentId: string) => Observable<void>
  >();

  readonly downloadDocument = input.required<
    (documentId: string) => Observable<Blob>
  >();

  readonly getDocumentConfigType = input.required<
    () => Observable<DocumentTypeConfiguration[]>
  >();

  readonly getDocumentMetadata = input.required<
    () => Observable<Record<string, MetadataConfiguration[]>>
  >();

  readonly removeDocument = input.required<
    (documentId: string) => Observable<void>
  >();

  readonly replacementDocument = input.required<
    (
      documentId: string,
      request: EditDocumentRequest
    ) => Observable<IDocumentAttachInformation>
  >();

  readonly caseDocuments = input<readonly ICaseDocument[]>([]);

  readonly refreshDocuments = input<() => void>(() => {});

  // ==================================================
  // INVESTMENT PROFILE
  // ==================================================

  readonly data: InvestmentTaskData = INVESTMENT_TASK;

  readonly form = createInvestmentProfileForm(this.data);

  readonly tabIndex = signal(0);
  readonly message = signal('');

  readonly status = computed(() => this.currentTask().status);

  readonly closed = computed(
    () =>
      this.status() === TaskStatus.COMPLETED ||
      this.status() === TaskStatus.REJECTED
  );

  readonly isReadOnly = computed(
    () => this.readOnly() || this.closed()
  );

  private savedDraft = this.form.getRawValue();

  // Temporary persistence contract, until API integration
  readonly saveInvestmentProfile = input.required<
    (
      caseId: string,
      taskId: number,
      request: ReturnType<typeof this.form.getRawValue>
    ) => Observable<unknown>
  >();

  // ==================================================
  // CONSTRUCTOR
  // ==================================================

  constructor() {
    const group = this.form.controls.sustainability;

    group.controls.preference.valueChanges
      .pipe(takeUntilDestroyed())
      .subscribe(() => {
        updatePercentageControls(group);
      });

    effect(() => {
      if (this.isReadOnly()) {
        this.form.disable({ emitEvent: false });
      } else {
        this.form.enable({ emitEvent: false });

        updatePercentageControls(
          this.form.controls.sustainability
        );
      }
    });
  }

  // ==================================================
  // TASK MANAGEMENT
  // ==================================================

  save(
    caseId: string,
    taskId: number,
    onSucceed: () => void
  ): void {
    if (this.isReadOnly() || this.saving()) {
      return;
    }

    const request = this.form.getRawValue();

    this.saving.set(true);

    this.saveInvestmentProfile()(caseId, taskId, request)
      .pipe(
        finalize(() => this.saving.set(false))
      )
      .subscribe({
        next: () => {
          this.savedDraft = request;
          this.form.markAsPristine();
          this.message.set('Draft saved.');

          onSucceed();
        },
        error: error => {
          console.error('[IP] SAVE ERROR', error);
          this.message.set('Unable to save investment profile.');
        }
      });
  }

  complete(
    caseId: string,
    taskId: number,
    onSucceed: () => void
  ): void {
    if (
      this.isReadOnly() ||
      this.saving() ||
      this.status() !== TaskStatus.OPENED
    ) {
      return;
    }

    if (this.form.invalid || this.form.pending) {
      this.form.markAllAsTouched();
      this.tabIndex.set(0);

      this.message.set(
        'Review the profile, ESG percentages and all four checks.'
      );

      return;
    }

    this.saving.set(true);

    this.#completionConfirmationModalService
      .openConfirmation()
      .afterClose
      .pipe(
        filter(confirmed => confirmed === true),
        switchMap(() =>
          this.caseService.completeTask(
            caseId,
            taskId,
            TaskType.INVESTMENT_PROFILE,
            this.form.getRawValue()
          )
        ),
        finalize(() => this.saving.set(false))
      )
      .subscribe({
        next: () => {
          this.form.markAsPristine();
          this.message.set('Task completed.');

          onSucceed();
        },
        error: error => {
          console.error('[IP] COMPLETE ERROR', error);
          this.message.set('Unable to complete investment profile.');
        }
      });
  }

  reject(
    caseId: string,
    taskId: number,
    onSucceed: () => void
  ): void {
    if (this.isReadOnly() || this.saving()) {
      return;
    }

    this.saving.set(true);

    this.#rejectionModalService
      .openRejectionModal()
      .afterClose
      .pipe(
        filter(
          (reason): reason is string =>
            typeof reason === 'string' &&
            reason.trim().length > 0
        ),
        switchMap(rejection =>
          this.caseService.rejectTask(
            caseId,
            taskId,
            TaskType.INVESTMENT_PROFILE,
            rejection,
            {
              rejectionReason: rejection
            }
          )
        ),
        finalize(() => this.saving.set(false))
      )
      .subscribe({
        next: () => {
          this.message.set('Task rejected.');

          onSucceed();
        },
        error: error => {
          console.error('[IP] REJECT ERROR', error);
          this.message.set('Unable to reject investment profile.');
        }
      });
  }

  // ==================================================
  // RESTORE DRAFT
  // ==================================================

  restore(): void {
    if (this.isReadOnly() || this.saving()) {
      return;
    }

    this.form.reset(this.savedDraft, {
      emitEvent: false
    });

    updatePercentageControls(
      this.form.controls.sustainability
    );

    this.message.set('Saved draft restored.');
  }

  // ==================================================
  // DOCUMENT MANAGEMENT
  // ==================================================

  // Keep your existing document methods unchanged.
}
