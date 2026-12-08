## Title

[Connect][Onboarding V2] Prevent concurrent case submissions triggered by multiple clicks on the Submit button

## Description

When an internal user clicks the Submit button multiple times in quick succession, multiple submission requests may be processed concurrently for the same Onboarding V2 case.

This behaviour has been reproduced and resulted in an optimistic locking error when saving the onboarding form in MongoDB.

Concurrent submissions may also lead to inconsistent case statuses between Connect and CMT, where the case is already active in CMT while Connect still displays a submission failure.

A subsequent submission attempt may result in a duplicate identifier error in the `case_dynamicscreen_data` table for the `CONNECT_FORM` data.

## Steps to reproduce

1. Create a new Onboarding V2 case.
2. Complete all mandatory sections.
3. Proceed to the Signature section.
4. Rapidly click the Submit button twice.
5. Observe the technical error displayed in Connect.

## Actual behaviour

- Multiple submission requests can be triggered for the same case.
- An optimistic locking error occurs when saving the onboarding form in MongoDB.
- A technical error is displayed to the user.
- Potential inconsistencies between Connect and CMT may occur.
- Subsequent submission attempts may fail due to duplicate data in CMT.

## Expected behaviour

- Only one submission process should be executed at a time for the same case.
- The Submit button should be disabled while the submission is in progress.
- Concurrent submission requests should be prevented at backend level, including across multiple application instances.
- Connect and CMT case statuses should remain consistent.
- Retrying a failed submission should not result in duplicate data in CMT.

## Technical considerations

**Frontend – Onboarding V2**

- Disable the Submit button immediately after the first click.
- Prevent multiple submission requests while a submission is in progress.
- Re-enable the button when the submission fails and a retry is allowed.

**Backend – Onboarding V2**

- Implement protection against concurrent submissions for the same case reference.
- Ensure that the protection works across multiple pods.
- Review the submission retry mechanism to handle partially successful CMT operations safely.

## Acceptance criteria

- [ ] Rapidly clicking the Submit button multiple times triggers only one submission request from the frontend.
- [ ] Concurrent backend submission requests for the same case do not trigger duplicate submission operations in CMT.
- [ ] Concurrent submissions do not result in an optimistic locking error.
- [ ] Retrying a failed submission does not generate duplicate `CONNECT_FORM` entries in CMT.
- [ ] The user can retry a submission when appropriate.
- [ ] Connect displays the correct submission status.
- [ ] The existing Onboarding V2 submission workflow is not impacted.
- [ ] Relevant unit and integration tests are implemented.

## Related production incident

- **Case reference:** NBD_2168597_20260727
- **Market:** Italy
- **Error code:** N501
- **Affected services:** Onboarding V2 and Case Management Connector.
