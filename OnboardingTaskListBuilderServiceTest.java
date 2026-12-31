import { FormControl, FormGroup, Validators } from '@angular/forms';
import {
  CheckAnswer,
  InvestmentTaskData,
  Preference,
} from './investment-profile.mock';

export const CHECK_FIELDS = [
  { key: 'profileApproved', label: 'Investment profile update approved', allowNA: false },
  { key: 'deviationReceived', label: 'Deviation form received', allowNA: true },
  { key: 'policyTypeApproved', label: 'Policy type approved', allowNA: false },
  { key: 'indemnitySigned', label: 'Indemnity letter signed?', allowNA: false },
] as const;

export const ESG_FIELDS = [
  { key: 'taxonomy', label: 'Taxonomy-aligned investments' },
  { key: 'sustainableInvestments', label: 'Sustainable investments' },
  { key: 'adverseImpacts', label: 'Principal adverse impacts' },
] as const;

function percentage(value: number | null, enabled: boolean) {
  return new FormControl<number | null>(
    { value, disabled: !enabled },
    [Validators.min(0), Validators.max(100)],
  );
}

function requiredAnswer() {
  return new FormControl<CheckAnswer | null>(null, Validators.required);
}

export function createInvestmentProfileForm(data: InvestmentTaskData) {
  const proposed = data.proposed;
  const esg = data.sustainability;
  const showPercentages = esg.preference === 'YES';

  return new FormGroup({
    profile: new FormGroup({
      level: new FormControl(proposed.level, {
        nonNullable: true,
        validators: Validators.required,
      }),
      date: new FormControl(proposed.date, {
        nonNullable: true,
        validators: Validators.required,
      }),
      deviationSigned: new FormControl(proposed.deviationSigned, {
        nonNullable: true,
      }),
      specialisedAfter2024: new FormControl(proposed.specialisedAfter2024, {
        nonNullable: true,
      }),
    }),
    sustainability: new FormGroup({
      preference: new FormControl<Preference>(esg.preference, {
        nonNullable: true,
      }),
      taxonomy: percentage(esg.taxonomy, showPercentages),
      sustainableInvestments: percentage(esg.sustainableInvestments, showPercentages),
      adverseImpacts: percentage(esg.adverseImpacts, showPercentages),
    }),
    checks: new FormGroup({
      profileApproved: requiredAnswer(),
      deviationReceived: requiredAnswer(),
      policyTypeApproved: requiredAnswer(),
      indemnitySigned: requiredAnswer(),
    }),
  });
}

export type InvestmentProfileForm = ReturnType<typeof createInvestmentProfileForm>;
export type ProfileGroup = InvestmentProfileForm['controls']['profile'];
export type SustainabilityGroup = InvestmentProfileForm['controls']['sustainability'];
export type CheckGroup = InvestmentProfileForm['controls']['checks'];

export function updatePercentageControls(group: SustainabilityGroup): void {
  for (const { key } of ESG_FIELDS) {
    const control = group.controls[key];

    if (group.enabled && group.controls.preference.value === 'YES') {
      control.enable({ emitEvent: false });
    } else {
      control.disable({ emitEvent: false });
    }
  }
}
