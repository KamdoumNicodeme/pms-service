import { Component, input } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { NzInputNumberModule } from 'ng-zorro-antd/input-number';
import { NzRadioModule } from 'ng-zorro-antd/radio';
import { ESG_FIELDS, SustainabilityGroup } from '../investment-profile.form';
import { Preference } from '../investment-profile.mock';

@Component({
  selector: 'app-investment-sustainability',
  standalone: true,
  imports: [ReactiveFormsModule, NzRadioModule, NzInputNumberModule],
  templateUrl: './sustainability.html',
  styleUrl: './sustainability.scss',
})
export class Sustainability {
  readonly currentPreference = input.required<Preference>();
  readonly form = input.required<SustainabilityGroup>();
  readonly fields = ESG_FIELDS;
}

         <details open>
  <summary>Sustainability</summary>

  <div class="body" [formGroup]="form()">
    <div class="preference">
      <span id="ip-preference">Sustainability preference</span>
      <span class="current">
        Current: {{ currentPreference() === 'YES' ? 'Yes' : 'No' }}
      </span>

      <nz-radio-group formControlName="preference"
                      aria-labelledby="ip-preference">
        <label nz-radio-button nzValue="YES">Yes</label>
        <label nz-radio-button nzValue="NO">No</label>
      </nz-radio-group>
    </div>

    @if (form().controls.preference.value === 'YES') {
      <div class="percentages">
        @for (field of fields; track field.key) {
          <div class="percentage">
            <label [attr.for]="'ip-esg-' + field.key">
              {{ field.label }} (%)
            </label>
            <nz-input-number
              [nzId]="'ip-esg-' + field.key"
              [formControlName]="field.key"
              [nzMin]="0"
              [nzMax]="100"
              [nzStep]="1"
            />
            @if (form().controls[field.key].invalid) {
              <small>Enter a percentage between 0 and 100.</small>
            }
          </div>
        }
      </div>
    }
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

.body { padding: 1rem; }

.preference {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: .75rem 2rem;
}

.current { color: var(--ip-muted); }

.percentages {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(10rem, 1fr));
  gap: 1rem;
  margin-top: 1rem;
}

.percentage {
  display: grid;
  align-content: start;
  gap: .4rem;
}

nz-input-number { width: 100%; }
small { color: #a52828; }

import { TestBed } from '@angular/core/testing';
import { provideNoopAnimations } from '@angular/platform-browser/animations';
import { createInvestmentProfileForm } from '../investment-profile.form';
import { INVESTMENT_TASK } from '../investment-profile.mock';
import { Sustainability } from './sustainability';

describe('Sustainability', () => {
  it('shows the percentage fields when the preference becomes Yes', async () => {
    await TestBed.configureTestingModule({
      imports: [Sustainability],
      providers: [provideNoopAnimations()],
    }).compileComponents();

    const fixture = TestBed.createComponent(Sustainability);
    const group = createInvestmentProfileForm(INVESTMENT_TASK).controls.sustainability;

    fixture.componentRef.setInput('form', group);
    fixture.componentRef.setInput('currentPreference', 'YES');
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelectorAll('nz-input-number').length).toBe(0);

    group.controls.preference.setValue('YES');
    fixture.changeDetectorRef.markForCheck();
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelectorAll('nz-input-number').length).toBe(3);
  });
});
