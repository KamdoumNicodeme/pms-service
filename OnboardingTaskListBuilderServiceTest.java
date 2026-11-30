import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

// Add your project package and imports for the builder, WebForm model,
// WebformUtils, ScreenDescription and DocumentDefinition.
@ExtendWith(MockitoExtension.class)
class TcfFundFlyerDocumentBuilderTest {

    private static final String POLICY_NUMBER = "P123456";
    private static final String TRANSACTION_NUMBER = "TR123456";
    private static final String COUNTRY_OF_LAW_WF = "COUNTRY_OF_LAW";
    private static final String POLICY_NUMBER_WF = "POLICY_NUMBER";
    private static final String TCF_GROUP = "TAILORED_COLLECTIVE_FUNDS";

    @InjectMocks
    private TcfFundFlyerDocumentBuilder builder;
    @Mock
    private WebForm webForm;
    @Mock
    private ScreenDescription screenDescription;

    private List<DocumentDefinition> documents;

    @BeforeEach
    void setUp() {
        documents = new ArrayList<>();
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"DE", "BE", "IT", "GB", "US"})
    void shouldNotBuildDocumentForNotAllowedCountries(String country) throws Exception {
        executeBuildDocument(country, createTcfGroup(createExistingTcf("0", true, "T00015")));
        assertThat(documents).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"FR", "SE", "SP", "PT", "LU", "FI"})
    void shouldBuildDocumentForAllAllowedCountries(String country) throws Exception {
        executeBuildDocument(country, createTcfGroup(createExistingTcf("0", true, "T00015")));
        assertDesignations("26/1 ICF_T00015");
    }

    @Test
    void shouldNotBuildDocumentWhenTcfGroupIsMissing() throws Exception {
        executeBuildDocument("LU", null);
        assertThat(documents).isEmpty();
    }

    @Test
    void shouldNotBuildDocumentWhenTcfGroupsAreEmpty() throws Exception {
        executeBuildDocument("LU", createTcfGroup());
        assertThat(documents).isEmpty();
    }

    @Test
    void shouldNotBuildDocumentWhenTcfGroupsAreNull() throws Exception {
        WebFormGroup parent = createTcfGroup();
        parent.setGroups(null);
        executeBuildDocument("LU", parent);
        assertThat(documents).isEmpty();
    }

    @Test
    void shouldNotBuildDocumentForExistingFundWhenIsNewIsFalse() throws Exception {
        executeBuildDocument("LU", createTcfGroup(createExistingTcf("0", false, "T00014")));
        assertThat(documents).isEmpty();
    }

    @Test
    void shouldBuildDocumentForNewExistingTcf() throws Exception {
        executeBuildDocument("LU", createTcfGroup(createExistingTcf("0", true, "T00015")));
        assertDesignations("26/1 ICF_T00015");
    }

    @Test
    void shouldBuildDocumentForNewOtherStrategyTcf() throws Exception {
        executeBuildDocument("LU", createTcfGroup(createOtherStrategyTcf("0", true)));
        assertDesignations("26/1 ICF_1");
    }

    @Test
    void shouldNotBuildDocumentForOtherStrategyWhenIsNewIsFalse() throws Exception {
        executeBuildDocument("LU", createTcfGroup(createOtherStrategyTcf("0", false)));
        assertThat(documents).isEmpty();
    }

    @Test
    void shouldNotBuildDocumentForStandardStrategyTcf() throws Exception {
        executeBuildDocument("LU", createTcfGroup(createStandardStrategyTcf("0", true)));
        assertThat(documents).isEmpty();
    }

    @Test
    void shouldNotBuildDocumentWhenIsNewFieldIsMissing() throws Exception {
        WebFormGroup fund = createExistingTcf("0", true, "T00015");
        fund.getBooleanFields().clear();
        executeBuildDocument("LU", createTcfGroup(fund));
        assertThat(documents).isEmpty();
    }

    @Test
    void shouldNotBuildDocumentWhenNoEligibleStrategyExists() throws Exception {
        executeBuildDocument("LU", createTcfGroup(createFund("0", true)));
        assertThat(documents).isEmpty();
    }

    @Test
    void shouldBuildSeparateDocumentsForMultipleExistingTcfs() throws Exception {
        executeBuildDocument("LU", createTcfGroup(
                createExistingTcf("0", true, "T00015"),
                createExistingTcf("1", true, "T00016")));
        assertDesignations("26/1 ICF_T00015", "26/1 ICF_T00016");
    }

    @Test
    void shouldIncrementIndexForMultipleOtherStrategies() throws Exception {
        executeBuildDocument("LU", createTcfGroup(
                createOtherStrategyTcf("0", true),
                createOtherStrategyTcf("1", true)));
        assertDesignations("26/1 ICF_1", "26/1 ICF_2");
    }

    @Test
    void shouldBuildOnlyThreeDocumentsForEligibleNewTcfs() throws Exception {
        executeBuildDocument("LU", createTcfGroup(
                createExistingTcf("0", false, "T00014"),
                createExistingTcf("1", true, "T00015"),
                createOtherStrategyTcf("2", true),
                createExistingTcf("3", true, "T00016"),
                createStandardStrategyTcf("4", true)));
        assertDesignations("26/1 ICF_T00015", "26/1 ICF_1", "26/1 ICF_T00016");
    }

    @Test
    void shouldIncrementIndexOnlyForEligibleOtherStrategies() throws Exception {
        executeBuildDocument("LU", createTcfGroup(
                createOtherStrategyTcf("0", false),
                createOtherStrategyTcf("1", true),
                createExistingTcf("2", true, "T00015"),
                createStandardStrategyTcf("3", true),
                createOtherStrategyTcf("4", true)));
        assertDesignations("26/1 ICF_1", "26/1 ICF_T00015", "26/1 ICF_2");
    }

    // Assertions check both document count and designation order.
    private void assertDesignations(String... expected) {
        assertThat(documents).hasSize(expected.length)
                .extracting(DocumentDefinition::getRelatedTo)
                .containsExactly(expected);
    }

    // Mock only the root lookups; keep nested WebForm navigation real.
    private void executeBuildDocument(String country, WebFormGroup tcfGroup) throws Exception {
        try (MockedStatic<WebformUtils> utils = Mockito.mockStatic(
                WebformUtils.class, Mockito.CALLS_REAL_METHODS)) {
            utils.when(() -> WebformUtils.getWebFormFieldValueById(webForm, COUNTRY_OF_LAW_WF))
                    .thenReturn(country);
            utils.when(() -> WebformUtils.getWebFormFieldValueById(webForm, POLICY_NUMBER_WF))
                    .thenReturn(POLICY_NUMBER);
            utils.when(() -> WebformUtils.getFirstWebFormGroupById(webForm, TCF_GROUP))
                    .thenReturn(tcfGroup);
            builder.buildDocument(webForm, screenDescription, TRANSACTION_NUMBER, documents);
        }
    }

    private WebFormTextField createTextField(String fieldId, String value) {
        WebFormTextField field = new WebFormTextField();
        field.setFieldId(fieldId);
        field.setValue(value);
        return field;
    }

    private WebFormBooleanField createBooleanField(String fieldId, boolean value) {
        WebFormBooleanField field = new WebFormBooleanField();
        field.setFieldId(fieldId);
        field.setValue(value);
        return field;
    }

    private WebFormGroup createGroup(String groupId) {
        WebFormGroup group = new WebFormGroup();
        group.setGroupId(groupId);
        group.setTextFields(new ArrayList<>());
        group.setBooleanFields(new ArrayList<>());
        group.setCalendarFields(new ArrayList<>());
        group.setBigDecimalFields(new ArrayList<>());
        group.setGroups(new ArrayList<>());
        return group;
    }

    private WebFormGroup createFund(String groupId, boolean isNew) {
        WebFormGroup fund = createGroup(groupId);
        fund.getBooleanFields().add(createBooleanField("IS_NEW", isNew));
        return fund;
    }

    private WebFormGroup createExistingTcf(String groupId, boolean isNew, String insurerCode) {
        WebFormGroup fund = createFund(groupId, isNew);
        WebFormGroup existing = createGroup("EXISTING_TCF");
        existing.getTextFields().add(createTextField("INSURER_CODE", insurerCode));
        fund.getGroups().add(existing);
        return fund;
    }

    private WebFormGroup createOtherStrategyTcf(String groupId, boolean isNew) {
        WebFormGroup fund = createFund(groupId, isNew);
        WebFormGroup strategy = createGroup("STRATEGY");
        strategy.getTextFields().add(createTextField("INVESTMENT_STRATEGY", "OTHER"));
        strategy.getTextFields().add(createTextField("OTHER_STRATEGY_NAME", "Custom investment strategy"));
        fund.getGroups().add(strategy);
        return fund;
    }

    private WebFormGroup createStandardStrategyTcf(String groupId, boolean isNew) {
        WebFormGroup fund = createFund(groupId, isNew);
        WebFormGroup strategy = createGroup("STRATEGY");
        strategy.getTextFields().add(createTextField("INVESTMENT_STRATEGY", "STANDARD"));
        strategy.getTextFields().add(createTextField("STANDARD_STRATEGY", "DEFENSIVE"));
        fund.getGroups().add(strategy);
        return fund;
    }

    private WebFormGroup createTcfGroup(WebFormGroup... funds) {
        WebFormGroup parent = createGroup(TCF_GROUP);
        parent.getGroups().addAll(Arrays.asList(funds));
        return parent;
    }
}
