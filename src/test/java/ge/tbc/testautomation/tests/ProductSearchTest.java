package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.steps.HomeSteps;
import ge.tbc.testautomation.steps.SearchResultSteps;
import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("E-commerce store")
@Feature("Product Search")
public class ProductSearchTest extends BaseTest {
    private HomeSteps homeSteps;
    private SearchResultSteps searchResultSteps;

    @BeforeMethod
    public void setUpSteps(){
        homeSteps = new HomeSteps(page);
        searchResultSteps = new SearchResultSteps(page);
    }

    @Test
    @Description("search for an existing product")
    @Severity(SeverityLevel.NORMAL)
    public void shouldFindProductByName(){
        homeSteps.openStore().searchForProduct(Constants.ECOMMERCE_SEARCH_PRODUCT);

        searchResultSteps.verifySearchHeading(Constants.ECOMMERCE_SEARCH_PRODUCT);
        searchResultSteps.verifyProductInResults(Constants.ECOMMERCE_SEARCH_PRODUCT);
    }
    @Test
    @Description("Search for nonexisstent product")
    @Severity(SeverityLevel.MINOR)
    public void shouldShowNoResultsForUnknownProduct(){
        homeSteps.openStore().searchForProduct(Constants.ECOMMERCE_UNKNOWN_PRODUCT);

        searchResultSteps.verifySearchHeading(Constants.ECOMMERCE_UNKNOWN_PRODUCT).verifyNoResultsMessageVisible().verifyNoProductCards();
    }
}
