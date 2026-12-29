package ge.tbc.testautomation.testng1.tests;

import ge.tbc.testautomation.testng1.tests.BaseCartTest;
import ge.tbc.testautomation.testng1.data.Constants;
import org.testng.annotations.Test;

import java.math.BigDecimal;

// Zephyr key: MSP-T25
// Zephyr URL: https://mamukakhalichashvili.atlassian.net/jira/software/projects/MSP/apps/3feb7ced-1450-4676-aded-099c99bf534b/2baaeb69-15ac-4955-8eb6-e346aa1567aa#/v2/testCase/MSP-T25/testScript?projectId=10034
public class CartQuantityUpdateTest extends BaseCartTest {
    private BigDecimal unitPrice;
    private String productName;

    @Test(description = "Zephyr step 1: Search for a product")
    public void searchForProduct() {
        homeSteps.openWebsite().enterProductName(Constants.PRODUCT_NAME).clickSearch();
        searchSteps.verifyHeading(Constants.PRODUCT_NAME).verifyProductVisible();
    }

    @Test(dependsOnMethods = "searchForProduct", description = "Zephyr step 2: Select a product and record its unit price")
    public void selectProductAndRecordUnitPrice() {
        searchSteps.selectProduct();
        productName = productSteps.readProductName();
        unitPrice = productSteps.verifyHeading(Constants.PRODUCT_NAME).readUnitPrice();
    }

    @Test(dependsOnMethods = "selectProductAndRecordUnitPrice", description = "Zephyr step 3: Add the product to the cart")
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

    @Test(dependsOnMethods = "checkShoppingCart", description = "Zephyr step 6: Update the product quantity")
    public void updateProductQuantity() {
        cartSteps.enterQuantity(Constants.UPDATED_QUANTITY).clickUpdate().verifyCartUpdated().verifyQuantity(String.valueOf(Constants.UPDATED_QUANTITY));
    }

    @Test(dependsOnMethods = "updateProductQuantity", description = "Zephyr step 7: Verify the product row total")
    public void verifyProductRowTotal() {
        cartSteps.verifyRowTotal(unitPrice, Constants.UPDATED_QUANTITY);
    }
}