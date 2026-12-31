

Hi,

I've started the frontend implementation of the new **Investment Profile Task**, which runs in parallel with the Change Client Information (CCI) task.

Here is a summary of what has been done and what still needs to be completed.

### What has been implemented

- Added the new `INVESTMENT_PROFILE` task type and integrated it into the Client Profiling task workflow.
- Created the `InvestmentProfile` component, reusing the existing Client Profiling header and case information.
- Implemented the main UI sections:
  - **Fund View:** displays fund information, risk scores, investment manager/advisor details and IMA type.
  - **Investment Profile:** displays current and proposed investment profile information.
  - **Sustainability:** provides sustainability preferences and ESG percentage fields.
  - **Checks and Controls:** includes the four validation checks with Yes / No / N/A options.
  - **Documents:** integrated the existing document management component.
- Added reactive forms for the investment profile, sustainability preferences and checks.
- Added basic form validation and initial Save, Restore, Complete and Reject logic.
- Implemented a resizable layout using `nz-splitter`, following the existing CCI design.
- Harmonised the styling of the different sections and checks with CCI.
- Used mock data to develop and preview the task because the backend integration is not yet available.

### What remains to be done

1. **Backend integration:** replace the mock data with the actual API responses once the Investment Profile Task is available in the backend.

2. **Save / Complete / Reject:** connect the current frontend actions to the corresponding backend services. The existing logic is currently local and must be adapted to persist the task data and update its status.

3. **Data mapping:** map the backend investment profile data, funds, sustainability preferences and checks to the frontend models and forms.

4. **Validation:** review the business validation rules, including mandatory fields, sustainability percentages and required checks before task completion.

5. **Document management:** verify the document upload, download, validation, rejection, replacement and removal flows with real backend data.

6. **UI / CSS:** finalise the spacing between the main content and the Checks and Controls panel, and verify scrolling, resizing and responsive behaviour.

7. **Testing:** complete the unit tests and perform end-to-end testing once the backend is ready.

### Important note

The frontend structure and most of the UI are already in place, but **the feature is not yet fully functional end-to-end**.

The main remaining work is the backend integration, data persistence, business validation and final testing.

The implementation can be continued from the existing `investment-profile` components.

Thanks!

