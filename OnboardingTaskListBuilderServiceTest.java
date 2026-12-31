import { Component, input, output } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzCheckboxModule } from 'ng-zorro-antd/checkbox';
import { NzInputModule } from 'ng-zorro-antd/input';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { ProfileGroup } from '../investment-profile.form';
import { InvestmentTaskData, PROFILE_LEVELS } from '../investment-profile.mock';

@Component({
  selector: 'app-profile-details',
  standalone: true,
  imports: [
    ReactiveFormsModule,
    NzButtonModule,
    NzCheckboxModule,
    NzInputModule,
    NzSelectModule,
  ],
  templateUrl: './profile-details.html',
  styleUrl: './profile-details.scss',
})
export class ProfileDetails {
  readonly current = input.required<InvestmentTaskData['current']>();
  readonly form = input.required<ProfileGroup>();
  readonly openDocuments = output<void>();
  readonly levels = PROFILE_LEVELS;
}

         <details open>
  <summary>Investment profile</summary>

  <div class="profile" [formGroup]="form()">
    <div class="comparison">
      <div class="row heading" aria-hidden="true">
        <span>Field</span><span>Current</span><span>Proposed</span>
      </div>

      <div class="row">
        <label for="ip-level">Investment profile</label>
        <span>{{ current().level }}</span>
        <nz-select nzId="ip-level" formControlName="level">
          @for (level of levels; track level) {
            <nz-option [nzValue]="level" [nzLabel]="level" />
          }
        </nz-select>
      </div>

      <div class="row">
        <label for="ip-date">Investment profile date</label>
        <span>{{ current().date }}</span>
        <input nz-input id="ip-date" type="date" formControlName="date" />
      </div>

      <div class="row">
        <span>Deviation signed?</span>
        <span>{{ current().deviationSigned ? 'Yes' : 'No' }}</span>
        <div class="deviation">
          <label nz-checkbox formControlName="deviationSigned">Signed</label>
          <button nz-button nzType="link" type="button"
                  (click)="openDocuments.emit()">
            Deviation form
          </button>
        </div>
      </div>

      <div class="row">
        <span>Policy type</span>
        <span>{{ current().policyType }}</span>
      </div>

      <div class="row">
        <span>Policy type upgrade form signed?</span>
        <span>{{ current().upgradeSigned ? 'Yes' : 'No' }}</span>
      </div>
    </div>

    <div class="specialised">
      <div>
        <span>Specialised investment form (&lt;2024)</span>
        <strong>{{ current().specialisedBefore2024 ? 'Yes' : 'No' }}</strong>
      </div>

      <div>
        <span>Specialised investment form (&gt;2024)</span>
        <small>Current: {{ current().specialisedAfter2024 ? 'Yes' : 'No' }}</small>
        <label nz-checkbox formControlName="specialisedAfter2024">
          Proposed form signed
        </label>
      </div>
    </div>
  </div>
</details>


  :host { display: block; }

summary {
  padding: .65rem 1rem;
  background: var(--ip-band);
  color: var(--ip-heading);
  font-weight: 600;
  cursor: pointer;
}

.profile {
  display: grid;
  grid-template-columns: minmax(0, 2fr) minmax(12rem, 1fr);
  gap: 1.25rem;
  padding: .75rem 1rem 1rem;
}

.row {
  display: grid;
  grid-template-columns: minmax(8rem, 1.3fr) minmax(5rem, .8fr) minmax(8rem, 1fr);
  align-items: center;
  gap: .6rem;
  padding: .45rem 0;
  border-bottom: 1px solid var(--ip-line);
}

.heading, small { color: var(--ip-muted); }
.heading { font-size: .8rem; }
nz-select, input { width: 100%; min-width: 0; }

.specialised {
  border-inline-start: 1px solid var(--ip-line);
  padding-inline-start: 1rem;
}

.specialised > div {
  display: grid;
  gap: .35rem;
  padding: .5rem 0;
}

.deviation {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
}

@media (max-width: 1050px) {
  .profile { grid-template-columns: 1fr; }
  .specialised { border: 0; padding: 0; }
}

@media (max-width: 600px) {
  .row { grid-template-columns: 1fr 1fr; }
  .row > :first-child { grid-column: 1 / -1; }
  .heading { display: none; }
}

import { TestBed } from '@angular/core/testing';
import { provideNoopAnimations } from '@angular/platform-browser/animations';
import { createInvestmentProfileForm } from '../investment-profile.form';
import { INVESTMENT_TASK } from '../investment-profile.mock';
import { ProfileDetails } from './profile-details';

describe('ProfileDetails', () => {
  it('writes the proposed date into the parent form', async () => {
    await TestBed.configureTestingModule({
      imports: [ProfileDetails],
      providers: [provideNoopAnimations()],
    }).compileComponents();

    const fixture = TestBed.createComponent(ProfileDetails);
    const group = createInvestmentProfileForm(INVESTMENT_TASK).controls.profile;

    fixture.componentRef.setInput('current', INVESTMENT_TASK.current);
    fixture.componentRef.setInput('form', group);
    fixture.detectChanges();

    const date: HTMLInputElement = fixture.nativeElement.querySelector('#ip-date');
    date.value = '2027-01-15';
    date.dispatchEvent(new Event('input'));

    expect(group.controls.date.value).toBe('2027-01-15');
  });
});
