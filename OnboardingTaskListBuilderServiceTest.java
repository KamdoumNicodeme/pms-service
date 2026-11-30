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
