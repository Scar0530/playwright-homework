package ge.tbc.testautomation.testng1.tests;

import ge.tbc.testautomation.testng1.tests.BaseCartTest;
import ge.tbc.testautomation.testng1.data.Constants;
import ge.tbc.testautomation.testng1.steps.HomeSteps;
import org.testng.annotations.Test;

// Zephyr key: MSP-T24
// Zephyr URL: https://mamukakhalichashvili.atlassian.net/jira/software/projects/MSP/apps/3feb7ced-1450-4676-aded-099c99bf534b/2baaeb69-15ac-4955-8eb6-e346aa1567aa#/v2/testCase/MSP-T24/testScript?projectId=10034
public class CartPersistenceTest extends BaseCartTest {

    private String productName;

    @Test(description = "Zephyr step 1: Search for a product")
    public void searchForProduct() {
        homeSteps.openWebsite().enterProductName(Constants.PRODUCT_NAME).clickSearch();
        searchSteps.verifyHeading(Constants.PRODUCT_NAME).verifyProductVisible();
    }

    @Test(dependsOnMethods = "searchForProduct", description = "Zephyr step 2: Select a product from search results")
    public void selectProductFromSearchResults() {
        searchSteps.selectProduct();
        productSteps.verifyHeading(Constants.PRODUCT_NAME);
        productName = productSteps.readProductName();

    }

    @Test(dependsOnMethods = "selectProductFromSearchResults", description = "Zephyr step 3: Add the product to the cart")
    public void addProductToCart() {
        productSteps.clickAddToCart().verifySuccessNotification(productName);
    }

    @Test(dependsOnMethods = "addProductToCart", description = "Zephyr step 4: Open the shopping cart")
    public void openShoppingCart() {
        productSteps.openCart();
        cartSteps.verifyCartOpened();
    }

    @Test(dependsOnMethods = "openShoppingCart", description = "Zephyr step 5: Check the shopping cart")
    public void checkShoppingCart() {
        cartSteps.verifySingleRow().verifyProductName(Constants.PRODUCT_NAME).verifyQuantity(Constants.SINGLE_QUANTITY);
    }

    @Test(dependsOnMethods = "checkShoppingCart", description = "Zephyr step 6: Reload the shopping cart page")
    public void reloadShoppingCartPage() {
        cartSteps.reload().verifySingleRow().verifyProductName(Constants.PRODUCT_NAME).verifyQuantity(Constants.SINGLE_QUANTITY);
    }
}