import { Component, input } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { CHECK_FIELDS, CheckGroup } from '../investment-profile.form';

@Component({
  selector: 'app-investment-check',
  standalone: true,
  imports: [ReactiveFormsModule, NzSelectModule],
  templateUrl: './check.html',
  styleUrl: './check.scss',
})
export class Check {
  readonly form = input.required<CheckGroup>();
  readonly fields = CHECK_FIELDS;

  get answered(): number {
    return this.fields.filter(({ key }) => this.form().controls[key].value !== null).length;
  }
}


<section class="checks" aria-labelledby="ip-check-title" [formGroup]="form()">
  <header>
    <h2 id="ip-check-title">Checks and controls</h2>
    <span>{{ answered }}/{{ fields.length }}</span>
  </header>

  @for (field of fields; track field.key) {
    <div class="check">
      <label [attr.for]="'ip-check-' + field.key">{{ field.label }}</label>

      <nz-select
        [nzId]="'ip-check-' + field.key"
        [formControlName]="field.key"
        nzPlaceHolder="Select"
      >
        <nz-option nzValue="YES" nzLabel="Yes" />
        <nz-option nzValue="NO" nzLabel="No" />
        @if (field.allowNA) {
          <nz-option nzValue="NA" nzLabel="N/A" />
        }
      </nz-select>
    </div>
  }
</section>

  :host { display: block; }

.checks {
  overflow: hidden;
  border: 1px solid var(--ip-line);
  border-radius: .5rem;
  background: white;
}

header, .check {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: .8rem;
  padding: .75rem 1rem;
}

header {
  background: var(--ip-band);
  color: var(--ip-heading);
}

h2 { margin: 0; font-size: .95rem; }
header span { font-variant-numeric: tabular-nums; }
.check + .check { border-top: 1px solid var(--ip-line); }
nz-select { flex: 0 0 5.75rem; }

import { TestBed } from '@angular/core/testing';
import { provideNoopAnimations } from '@angular/platform-browser/animations';
import { createInvestmentProfileForm } from '../investment-profile.form';
import { INVESTMENT_TASK } from '../investment-profile.mock';
import { Check } from './check';

describe('Check', () => {
  it('counts N/A as an answer for the deviation form', async () => {
    await TestBed.configureTestingModule({
      imports: [Check],
      providers: [provideNoopAnimations()],
    }).compileComponents();

    const fixture = TestBed.createComponent(Check);
    const group = createInvestmentProfileForm(INVESTMENT_TASK).controls.checks;
    fixture.componentRef.setInput('form', group);
    fixture.detectChanges();

    expect(fixture.componentInstance.answered).toBe(0);

    group.controls.deviationReceived.setValue('NA');
    expect(fixture.componentInstance.answered).toBe(1);
    expect(group.invalid).toBe(true);
  });
});
