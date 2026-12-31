import { Component, computed, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { ReactiveFormsModule } from '@angular/forms';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzDropDownModule } from 'ng-zorro-antd/dropdown';
import { NzMenuModule } from 'ng-zorro-antd/menu';
import { NzTabsModule } from 'ng-zorro-antd/tabs';

import { Check } from './check/check';
import { InvestmentReview } from './investment-review/investment-review';
import { ProfileDetails } from './profile-details/profile-details';
import { Sustainability } from './sustainability/sustainability';
import {
  createInvestmentProfileForm,
  updatePercentageControls,
} from './investment-profile.form';
import { INVESTMENT_TASK, TaskStatus } from './investment-profile.mock';

@Component({
  selector: 'app-investment-profile',
  standalone: true,
  imports: [
    ReactiveFormsModule,
    NzButtonModule,
    NzDropDownModule,
    NzMenuModule,
    NzTabsModule,
    InvestmentReview,
    ProfileDetails,
    Sustainability,
    Check,
  ],
  templateUrl: './investment-profile.html',
  styleUrl: './investment-profile.scss',
})
export class InvestmentProfile {
  readonly data = INVESTMENT_TASK;
  readonly form = createInvestmentProfileForm(this.data);
  readonly tabIndex = signal(0);
  readonly status = signal<TaskStatus>('Opened');
  readonly message = signal('');
  readonly closed = computed(() =>
    this.status() === 'Completed' || this.status() === 'Rejected'
  );

  private savedDraft = this.form.getRawValue();

  constructor() {
    const group = this.form.controls.sustainability;

    group.controls.preference.valueChanges
      .pipe(takeUntilDestroyed())
      .subscribe(() => updatePercentageControls(group));
  }

  save(): void {
    if (this.closed()) return;

    this.savedDraft = this.form.getRawValue();
    this.form.markAsPristine();
    this.message.set('Draft saved.');
  }

  restore(): void {
    if (this.closed()) return;

    this.form.reset(this.savedDraft, { emitEvent: false });
    updatePercentageControls(this.form.controls.sustainability);
    this.message.set('Saved draft restored.');
  }

  toggleHold(): void {
    if (this.closed()) return;

    this.status.update(status => status === 'On hold' ? 'Opened' : 'On hold');
    this.message.set(`Task status: ${this.status()}.`);
  }

  reject(): void {
    if (this.closed()) return;

    this.status.set('Rejected');
    this.form.disable({ emitEvent: false });
    this.message.set('Task rejected.');
  }

  complete(): void {
    if (this.closed() || this.status() === 'On hold') return;

    if (this.form.invalid) {
      this.form.markAllAsTouched();
      this.tabIndex.set(0);
      this.message.set('Review the profile, ESG percentages and all four checks.');
      return;
    }

    this.savedDraft = this.form.getRawValue();
    this.status.set('Completed');
    this.form.disable({ emitEvent: false });
    this.message.set('Task completed.');
  }
}


  <article class="task">
  <header class="task-header">
    <div class="title">
      <h1>Change Profiling – {{ data.reference }} – Investment Profile Task</h1>
      <span class="status">{{ status() }}</span>
    </div>

    <div class="actions">
      <button nz-button type="button"
              [disabled]="closed() || form.pristine"
              (click)="save()">
        Save
      </button>

      <button nz-button nz-dropdown type="button"
              nzTrigger="click"
              [nzDropdownMenu]="statusMenu"
              [disabled]="closed()">
        Status ▾
      </button>

      <nz-dropdown-menu #statusMenu="nzDropdownMenu">
        <ul nz-menu>
          <li nz-menu-item (click)="toggleHold()">
            {{ status() === 'On hold' ? 'Resume task' : 'Put on hold' }}
          </li>
          <li nz-menu-item (click)="restore()">Restore saved draft</li>
        </ul>
      </nz-dropdown-menu>

      <button nz-button type="button" [disabled]="closed()" (click)="reject()">
        Reject
      </button>
      <button nz-button nzType="primary" type="button"
              [disabled]="closed() || status() === 'On hold'"
              (click)="complete()">
        Complete
      </button>
    </div>
  </header>

  <dl class="case-info">
    <div><dt>Policy number</dt><dd>{{ data.policyNumber }}</dd></div>
    <div><dt>Case owner</dt><dd>{{ data.caseOwner }}</dd></div>
    <div><dt>B/Code</dt><dd>{{ data.brokerCode }}</dd></div>
    <div><dt>Transaction ID</dt><dd>{{ data.transactionId }}</dd></div>
  </dl>

  @if (message()) {
    <p class="feedback" role="status">{{ message() }}</p>
  }

  <div class="workspace">
    <main>
      <nz-tabset
        [nzSelectedIndex]="tabIndex()"
        (nzSelectedIndexChange)="tabIndex.set($event)"
      >
        <nz-tab nzTitle="Investment Profile Review">
          <div class="sections">
            <app-investment-review [funds]="data.funds" />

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
          <ng-content select="[investmentDocuments]" />
        </nz-tab>
      </nz-tabset>
    </main>

    <aside aria-label="Task checks">
      <app-investment-check [form]="form.controls.checks" />
    </aside>
  </div>
</article>

            :host {
  --ip-heading: #785b2e;
  --ip-band: #f0ebe2;
  --ip-line: #e6dfd3;
  --ip-muted: #716d65;

  display: block;
  color: #292722;
  font: inherit;
}

.task {
  padding: 1rem;
  background: #fff;
}

.task-header, .title, .actions {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
}

.task-header {
  justify-content: space-between;
  gap: .8rem;
}

.title, .actions { gap: .5rem; }

h1 {
  margin: 0;
  color: var(--ip-heading);
  font-size: clamp(1rem, 1.5vw, 1.25rem);
  font-weight: 600;
}

.status {
  padding: .15rem .65rem;
  border: 1px solid #9ed5f6;
  border-radius: 1rem;
  background: #edf8ff;
  color: #175c85;
  font-size: .8rem;
}

.actions button[nztype='primary']:enabled {
  background-color: var(--ip-heading);
  border-color: var(--ip-heading);
}

.case-info {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  margin: 1rem 0;
  padding: .65rem;
  border: 1px solid var(--ip-line);
  border-radius: .4rem;
  background: #faf8f4;
}

.case-info > div {
  padding-inline: .8rem;
  border-inline-start: 1px solid var(--ip-line);
}

.case-info > div:first-child { border: 0; }

dt {
  color: var(--ip-muted);
  font-size: .72rem;
  text-transform: uppercase;
}

dd { margin: .15rem 0 0; }

.workspace {
  display: grid;
  grid-template-columns: minmax(0, 1fr) minmax(17rem, 26%);
  align-items: start;
  gap: 1.25rem;
}

main { min-width: 0; }

.sections {
  display: grid;
  gap: 1rem;
}

.feedback {
  margin: 0 0 .75rem;
  color: var(--ip-heading);
}

@media (max-width: 900px) {
  .workspace { grid-template-columns: 1fr; }
  .case-info { grid-template-columns: repeat(2, 1fr); gap: .75rem; }
}

@media (max-width: 540px) {
  .task { padding: .6rem; }
  .case-info { grid-template-columns: 1fr; }
  .case-info > div { border: 0; }
}

import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideNoopAnimations } from '@angular/platform-browser/animations';
import { InvestmentProfile } from './investment-profile';

describe('InvestmentProfile', () => {
  let fixture: ComponentFixture<InvestmentProfile>;
  let component: InvestmentProfile;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [InvestmentProfile],
      providers: [provideNoopAnimations()],
    }).compileComponents();

    fixture = TestBed.createComponent(InvestmentProfile);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('keeps the task open while checks are missing', () => {
    component.complete();

    expect(component.status()).toBe('Opened');
    expect(component.form.controls.checks.touched).toBe(true);
  });

  it('restores the saved draft and the ESG control state', () => {
    const group = component.form.controls.sustainability;

    group.controls.preference.setValue('YES');
    group.controls.taxonomy.setValue(30);
    component.save();

    group.controls.preference.setValue('NO');
    expect(group.controls.taxonomy.disabled).toBe(true);

    component.restore();

    expect(group.controls.preference.value).toBe('YES');
    expect(group.controls.taxonomy.enabled).toBe(true);
    expect(group.controls.taxonomy.value).toBe(30);
  });

  it('completes the task after the four checks are answered', () => {
    component.form.controls.checks.setValue({
      profileApproved: 'YES',
      deviationReceived: 'NA',
      policyTypeApproved: 'YES',
      indemnitySigned: 'YES',
    });

    component.complete();

    expect(component.status()).toBe('Completed');
    expect(component.form.disabled).toBe(true);
  });
});
