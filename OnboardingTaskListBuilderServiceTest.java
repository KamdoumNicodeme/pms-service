**Investigation outcome**

During the investigation, the issue was reproduced by rapidly clicking the Submit button twice on a newly created Onboarding V2 case.

This resulted in an optimistic locking error when saving the onboarding form in MongoDB, indicating concurrent modifications of the same entity.

Concurrent submission requests are therefore considered the most likely root cause of the reported issue. This could explain the inconsistency between Connect and CMT, as well as the duplicate identifier error encountered during subsequent submission attempts.

A similar issue was previously identified in Addition V2.

A dedicated maintenance ticket has been created to address this issue by preventing concurrent submissions at both frontend and backend levels and ensuring that subsequent submission attempts are handled safely.

The investigation can therefore be closed, and the corrective implementation will be tracked under the related MTN ticket.
