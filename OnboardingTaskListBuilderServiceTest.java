import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// Add project package/imports. Replace TcfFundFlyerDocumentBuilderService
// with the actual production class name if different.
public class TcfFundFlyerDocumentBuilderServiceTest
        extends AbstractDocumentBuilderServiceTest<TcfFundFlyerDocumentBuilderService> {

    private static final String TCF_GROUP = "TAILORED_COLLECTIVE_FUNDS";
    private static final String COUNTRY_OF_LAW = "COUNTRY_OF_LAW";

    @BeforeEach
    void setUp() {
        documentBuilderService = new TcfFundFlyerDocumentBuilderService();
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"DE", "BE", "IT"})
    void buildFundFlyer_countryNotAllowed_KO(String country) throws Exception {
        WebForm webForm = createWebForm(country, existing("0", true, "T00015"));
        assertNoDocument(webForm);
    }

    @ParameterizedTest
    @ValueSource(strings = {"FR", "SE", "SP", "PT", "LU", "FI"})
    void buildFundFlyer_countryAllowed_OK(String country) throws Exception {
        WebForm webForm = createWebForm(country, existing("0", true, "T00015"));
        assertSingleDocument(webForm, "26/1 ICF_T00015");
    }

    @Test
    void buildFundFlyer_tcfGroupNotFound_KO() throws Exception {
        WebForm webForm = createWebForm("LU");
        getTcfGroup(webForm).setGroupId("OTHER");
        assertNoDocument(webForm);
    }

    @Test
    void buildFundFlyer_tcfGroupsEmpty_KO() throws Exception {
        assertNoDocument(createWebForm("LU"));
    }

    @Test
    void buildFundFlyer_tcfGroupsNull_KO() throws Exception {
        WebForm webForm = createWebForm("LU");
        getTcfGroup(webForm).setGroups(null);
        assertNoDocument(webForm);
    }

    @Test
    void buildFundFlyer_existingFundNotNew_KO() throws Exception {
        assertNoDocument(createWebForm("LU", existing("0", false, "T00014")));
    }

    @Test
    void buildFundFlyer_isNewMissing_KO() throws Exception {
        WebFormGroup fund = existing("0", true, "T00015");
        fund.getBooleanFields().clear();
        assertNoDocument(createWebForm("LU", fund));
    }

    @Test
    void buildFundFlyer_existingFundNew_OK() throws Exception {
        assertSingleDocument(createWebForm("LU", existing("0", true, "T00015")),
                "26/1 ICF_T00015");
    }

    @Test
    void buildFundFlyer_otherStrategyNew_OK() throws Exception {
        assertSingleDocument(createWebForm("LU", strategy("0", true, true)), "26/1 ICF_1");
    }

    @Test
    void buildFundFlyer_otherStrategyNotNew_KO() throws Exception {
        assertNoDocument(createWebForm("LU", strategy("0", false, true)));
    }

    @Test
    void buildFundFlyer_standardStrategy_KO() throws Exception {
        assertNoDocument(createWebForm("LU", strategy("0", true, false)));
    }

    @Test
    void buildFundFlyer_strategyMissing_KO() throws Exception {
        assertNoDocument(createWebForm("LU", fund("0", true)));
    }

    @Test
    void buildFundFlyer_multipleExistingFunds_OK() throws Exception {
        assertDocuments(createWebForm("LU", existing("0", true, "T00015"),
                existing("1", true, "T00016")), "26/1 ICF_T00015", "26/1 ICF_T00016");
    }

    @Test
    void buildFundFlyer_multipleOtherStrategies_OK() throws Exception {
        assertDocuments(createWebForm("LU", strategy("0", true, true),
                strategy("1", true, true)), "26/1 ICF_1", "26/1 ICF_2");
    }

    @Test
    void buildFundFlyer_mixedFunds_threeDocuments_OK() throws Exception {
        WebForm webForm = createWebForm("LU",
                existing("0", false, "T00014"),
                existing("1", true, "T00015"),
                strategy("2", true, true),
                existing("3", true, "T00016"),
                strategy("4", true, false));
        assertDocuments(webForm, "26/1 ICF_T00015", "26/1 ICF_1", "26/1 ICF_T00016");
    }

    private void assertNoDocument(WebForm webForm) throws Exception {
        ScreenDescription screenDescription = ChecklistBuilderServiceHelper.createScreenDescription();
        Assertions.assertNull(buildDocumentDefinition(webForm, screenDescription));
        assertDocuments(webForm); // also verifies that the complete list is empty
    }

    private void assertSingleDocument(WebForm webForm, String expected) throws Exception {
        ScreenDescription screenDescription = ChecklistBuilderServiceHelper.createScreenDescription();
        DocumentDefinition document = buildDocumentDefinition(webForm, screenDescription);
        Assertions.assertNotNull(document);
        Assertions.assertEquals(expected, document.getRelatedTo());
        assertDocuments(webForm, expected);
    }

    private void assertDocuments(WebForm webForm, String... expected) throws Exception {
        ScreenDescription screenDescription = ChecklistBuilderServiceHelper.createScreenDescription();
        List<DocumentDefinition> documents = new ArrayList<>();
        // Call the public builder directly to inspect all documents, not just the first.
        documentBuilderService.buildDocument(webForm, screenDescription, "TR123456", documents);
        Assertions.assertEquals(expected.length, documents.size());
        Assertions.assertEquals(List.of(expected), documents.stream()
                .map(DocumentDefinition::getRelatedTo).toList());
    }

    private WebForm createWebForm(String country, WebFormGroup... funds) throws Exception {
        WebForm webForm = WebFormBuilderServiceHelper.createWebForm();
        TextWebFormField countryField = (TextWebFormField) Objects.requireNonNull(
                WebformUtils.getFirstWebFormField(webForm, COUNTRY_OF_LAW),
                "Add COUNTRY_OF_LAW to the shared test fixture if missing");
        countryField.setValue(country);
        WebFormGroup parent = WebformUtils.getFirstWebFormGroupById(webForm, TCF_GROUP);
        if (parent == null) {
            parent = group(TCF_GROUP);
            // Assumes WebForm exposes setGroups/getGroups; adapt to fixture root if needed.
            List<WebFormGroup> groups = new ArrayList<>();
            if (webForm.getGroups() != null) {
                groups.addAll(webForm.getGroups());
            }
            groups.add(parent);
            webForm.setGroups(groups);
        }
        parent.setGroups(new ArrayList<>(List.of(funds)));
        return webForm;
    }

    private WebFormGroup getTcfGroup(WebForm webForm) {
        return Objects.requireNonNull(WebformUtils.getFirstWebFormGroupById(webForm, TCF_GROUP));
    }

    private WebFormGroup group(String id) {
        WebFormGroup group = new WebFormGroup();
        group.setGroupId(id);
        group.setTextFields(new ArrayList<>());
        group.setBooleanFields(new ArrayList<>());
        group.setCalendarFields(new ArrayList<>());
        group.setBigDecimalFields(new ArrayList<>());
        group.setGroups(new ArrayList<>());
        return group;
    }

    private TextWebFormField text(String id, String value) {
        TextWebFormField field = new TextWebFormField();
        field.setFieldId(id);
        field.setValue(value);
        return field;
    }

    private WebFormGroup fund(String id, boolean isNew) {
        WebFormGroup fund = group(id);
        // BooleanWebFormField name inferred from TextWebFormField convention.
        BooleanWebFormField field = new BooleanWebFormField();
        field.setFieldId("IS_NEW");
        field.setValue(isNew);
        fund.getBooleanFields().add(field);
        return fund;
    }

    private WebFormGroup existing(String id, boolean isNew, String insurerCode) {
        WebFormGroup fund = fund(id, isNew);
        WebFormGroup existing = group("EXISTING_TCF");
        existing.getTextFields().add(text("INSURER_CODE", insurerCode));
        fund.getGroups().add(existing);
        return fund;
    }

    private WebFormGroup strategy(String id, boolean isNew, boolean other) {
        WebFormGroup fund = fund(id, isNew);
        WebFormGroup strategy = group("STRATEGY");
        strategy.getTextFields().add(text("INVESTMENT_STRATEGY", other ? "OTHER" : "STANDARD"));
        if (other) {
            strategy.getTextFields().add(text("OTHER_STRATEGY_NAME", "Custom strategy"));
        }
        fund.getGroups().add(strategy);
        return fund;
    }
}
