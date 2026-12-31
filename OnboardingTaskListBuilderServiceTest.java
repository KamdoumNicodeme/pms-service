<details open>
  <summary>Investment profile</summary>

  <div class="section-content" [formGroup]="form()">

    <div class="profile-layout">

      <div class="comparison">

        <table class="comparison-table">

          <thead>
            <tr>
              <th scope="col">Field</th>
              <th scope="col">Current</th>
              <th scope="col">Proposed</th>
            </tr>
          </thead>

          <tbody>

            <!-- Investment profile -->
            <tr>
              <td>Investment profile</td>

              <td>{{ current().level || '-' }}</td>

              <td>
                <nz-select
                  formControlName="level"
                  nzPlaceHolder="Select profile"
                  nzAllowClear
                >
                  <nz-option
                    nzValue="1"
                    nzLabel="1 - Conservative"
                  />

                  <nz-option
                    nzValue="2"
                    nzLabel="2 - Moderate"
                  />

                  <nz-option
                    nzValue="3"
                    nzLabel="3 - Balanced"
                  />

                  <nz-option
                    nzValue="4"
                    nzLabel="4 - Active"
                  />

                  <nz-option
                    nzValue="5"
                    nzLabel="5 - Aggressive"
                  />
                </nz-select>

                @if (
                  form().controls.level.touched &&
                  form().controls.level.invalid
                ) {
                  <span class="error-message">
                    Investment profile is required.
                  </span>
                }
              </td>
            </tr>

            <!-- Investment profile date -->
            <tr>
              <td>Investment profile date</td>

              <td>{{ current().date || '-' }}</td>

              <td>
                <input
                  nz-input
                  type="date"
                  formControlName="date"
                  aria-label="Proposed investment profile date"
                />

                @if (
                  form().controls.date.touched &&
                  form().controls.date.invalid
                ) {
                  <span class="error-message">
                    A valid date is required.
                  </span>
                }
              </td>
            </tr>

            <!-- Deviation signed -->
            <tr>
              <td>Deviation signed?</td>

              <td>
                {{ current().deviationSigned ? 'Yes' : 'No' }}
              </td>

              <td>
                <div class="deviation-actions">

                  <label
                    nz-checkbox
                    formControlName="deviationSigned"
                  >
                    Signed
                  </label>

                  <button
                    nz-button
                    nzType="link"
                    type="button"
                    (click)="openDocuments.emit()"
                  >
                    Deviation form
                  </button>

                </div>
              </td>
            </tr>

            <!-- Policy type -->
            <tr>
              <td>Policy type</td>

              <td>{{ current().policyType || '-' }}</td>

              <td></td>
            </tr>

            <!-- Policy type upgrade form -->
            <tr>
              <td>Policy type upgrade form signed?</td>

              <td>
                {{
                  current().policyTypeUpgradeSigned
                    ? 'Yes'
                    : 'No'
                }}
              </td>

              <td></td>
            </tr>

          </tbody>

        </table>

      </div>

      <!-- Specialised investment forms -->
      <div class="specialised-forms">

        <div class="form-card">

          <p class="form-card-title">
            Specialised investment form (&lt;2024)
          </p>

          <strong>
            {{
              current().specialisedFormBefore2024
                ? 'Yes'
                : 'No'
            }}
          </strong>

        </div>

        <div class="form-card">

          <p class="form-card-title">
            Specialised investment form (&gt;2024)
          </p>

          <span class="current-value">
            Current:
            {{
              current().specialisedFormAfter2024
                ? 'Yes'
                : 'No'
            }}
          </span>

          <label
            nz-checkbox
            formControlName="specialisedFormAfter2024"
          >
            Proposed form signed
          </label>

        </div>

      </div>

    </div>

  </div>

</details>
