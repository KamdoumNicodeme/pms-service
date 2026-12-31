import { Component, input } from '@angular/core';
import { NzTabsModule } from 'ng-zorro-antd/tabs';
import { Fund } from '../investment-profile.mock';

@Component({
  selector: 'app-investment-review',
  standalone: true,
  imports: [NzTabsModule],
  templateUrl: './investment-review.html',
  styleUrl: './investment-review.scss',
})
export class InvestmentReview {
  readonly funds = input.required<readonly Fund[]>();
}

         <details open>
  <summary>Fund view</summary>

  @if (funds().length) {
    <nz-tabset>
      @for (fund of funds(); track fund.id) {
        <nz-tab [nzTitle]="fund.type + ' ' + fund.id">
          <div class="fund">
            <dl>
              <dt>Current fund LIA risk score</dt>
              <dd>{{ fund.fundRisk }}</dd>

              <dt>Investment manager / advisor</dt>
              <dd>{{ fund.advisorId }}</dd>

              <dt>Investment manager / advisor name</dt>
              <dd>{{ fund.advisorName }}</dd>

              <dt>IMA type</dt>
              <dd>{{ fund.imaType }}</dd>
            </dl>

            <dl>
              <dt>Current policy risk level</dt>
              <dd>{{ fund.policyRisk }}</dd>
            </dl>
          </div>
        </nz-tab>
      }
    </nz-tabset>
  } @else {
    <p>No funds available.</p>
  }
</details>



          :host { display: block; }

summary {
  padding: .65rem 1rem;
  background: var(--ip-band);
  color: var(--ip-heading);
  font-weight: 600;
  cursor: pointer;
}

.fund {
  display: grid;
  grid-template-columns: 3fr 2fr;
  gap: 1.5rem;
  padding: .75rem 1rem 1rem;
}

dl {
  display: grid;
  grid-template-columns: minmax(9rem, 1fr) 1fr;
  align-content: start;
  gap: .55rem 1rem;
  margin: 0;
}

dt { color: var(--ip-muted); }
dd { margin: 0; }
p { padding: .75rem 1rem; }

@media (max-width: 760px) {
  .fund { grid-template-columns: 1fr; }
}



           import { TestBed } from '@angular/core/testing';
import { provideNoopAnimations } from '@angular/platform-browser/animations';
import { INVESTMENT_TASK } from '../investment-profile.mock';
import { InvestmentReview } from './investment-review';

describe('InvestmentReview', () => {
  it('displays the PCP and SAF fund tabs', async () => {
    await TestBed.configureTestingModule({
      imports: [InvestmentReview],
      providers: [provideNoopAnimations()],
    }).compileComponents();

    const fixture = TestBed.createComponent(InvestmentReview);
    fixture.componentRef.setInput('funds', INVESTMENT_TASK.funds);
    fixture.detectChanges();

    const text = fixture.nativeElement.textContent;
    expect(text).toContain('PCP 00521');
    expect(text).toContain('SAF 00982');
  });
});

          
