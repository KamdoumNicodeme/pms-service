
import {
  Component,
  computed,
  input,
  signal,
} from '@angular/core';
import { ReactiveFormsModule, FormGroup } from '@angular/forms';
import { toObservable, toSignal } from '@angular/core/rxjs-interop';
import { map, startWith, switchMap } from 'rxjs';

// Adapter le chemin à celui de ton composant existant
import { SegmentedChoice } from 'PATH_TO_SEGMENTED_CHOICE';

interface CheckOption {
  value: string;
  label: string;
}

@Component({
  selector: 'app-investment-check',
  standalone: true,
  imports: [
    ReactiveFormsModule,
    SegmentedChoice,
  ],
  templateUrl: './check.component.html',
  styleUrl: './check.component.scss',
})
export class Check {
  readonly form = input.required<FormGroup>();

  private readonly checkFields = [
    'investmentProfileUpdateApproved',
    'deviationFormReceived',
    'policyTypeApproved',
    'indemnityLetterSigned',
  ] as const;

  readonly total = this.checkFields.length;

  readonly yesNoOptions = signal<readonly CheckOption[]>([
    { value: 'YES', label: 'Yes' },
    { value: 'NO', label: 'No' },
  ]);

  readonly yesNoNAOptions = signal<readonly CheckOption[]>([
    { value: 'YES', label: 'Yes' },
    { value: 'NO', label: 'No' },
    { value: 'N/A', label: 'N/A' },
  ]);

  readonly completed = toSignal(
    toObservable(this.form).pipe(
      switchMap(form =>
        form.valueChanges.pipe(
          startWith(form.getRawValue()),
          map(() =>
            this.checkFields.filter(key => {
              const value = form.get(key)?.value;

              return (
                value !== null &&
                value !== undefined &&
                value !== ''
              );
            }).length
          )
        )
      )
    ),
    { initialValue: 0 }
  );

  readonly isComplete = computed(
    () => this.completed() === this.total
  );

  readonly progress = computed(
    () => this.total > 0
      ? (this.completed() / this.total) * 100
      : 0
  );
}
