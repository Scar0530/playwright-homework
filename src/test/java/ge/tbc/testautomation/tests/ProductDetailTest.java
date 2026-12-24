package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.homework3.pages.HomePage;
import ge.tbc.testautomation.steps.HomeSteps;
import ge.tbc.testautomation.steps.ProductSteps;
import ge.tbc.testautomation.steps.SearchResultSteps;
import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("E-commerce store")
@Feature("Product details")
public class ProductDetailTest extends BaseTest {
    private HomeSteps homeSteps;
    private SearchResultSteps searchResultSteps;
    private ProductSteps productSteps;

    @BeforeMethod
    public void setUpSteps(){
        homeSteps = new HomeSteps(page);
        searchResultSteps = new SearchResultSteps(page);
        productSteps = new ProductSteps(page);
    }

    @Test
    @Description("Verify product details")
    @Severity(SeverityLevel.NORMAL)
    public void shouldOpenSelectedProductDetails() {
        homeSteps.openStore().searchForProduct(Constants.ECOMMERCE_SEARCH_PRODUCT);

        searchResultSteps.verifySearchHeading(Constants.ECOMMERCE_SEARCH_PRODUCT).openProduct(Constants.ECOMMERCE_SEARCH_PRODUCT);

        productSteps.verifyProductName(Constants.ECOMMERCE_SEARCH_PRODUCT).verifyProductPrice().verifyAddToCartButton();
    }
}
