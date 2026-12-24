package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.steps.HomeSteps;
import ge.tbc.testautomation.steps.SearchResultSteps;
import ge.tbc.testautomation.steps.ProductSteps;
import ge.tbc.testautomation.steps.CartSteps;

import io.qameta.allure.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("E-commerce store")
@Feature("Shopping Cart")
public class ShoppingCartTest extends BaseTest {

    private HomeSteps homeSteps;
    private SearchResultSteps searchResultSteps;
    private ProductSteps productSteps;
    private CartSteps cartSteps;

    @BeforeMethod
    public void setUpSteps() {
        homeSteps = new HomeSteps(page);
        searchResultSteps = new SearchResultSteps(page);
        productSteps = new ProductSteps(page);
        cartSteps = new CartSteps(page);
    }

    @Test
    @Description("Add a product to the shopping cart and verify it is displayed")
    @Severity(SeverityLevel.NORMAL)
    public void shouldDisplayAddedProductInCart() {

        homeSteps.openStore()
                .searchForProduct(Constants.ECOMMERCE_SEARCH_PRODUCT);

        searchResultSteps
                .verifySearchHeading(Constants.ECOMMERCE_SEARCH_PRODUCT)
                .openProduct(Constants.ECOMMERCE_SEARCH_PRODUCT);

        productSteps
                .verifyProductName(Constants.ECOMMERCE_SEARCH_PRODUCT)
                .addToCart(Constants.ECOMMERCE_SEARCH_PRODUCT);

        homeSteps.openCart();

        cartSteps
                .verifyProductRow(Constants.ECOMMERCE_SEARCH_PRODUCT)
                .verifyProductQuantity(Constants.ECOMMERCE_SEARCH_PRODUCT, "1");
    }

    @Test
    @Description("Remove a product from the shopping cart")
    @Severity(SeverityLevel.NORMAL)
    public void shouldRemoveProductFromCart() {

        homeSteps.openStore()
                .searchForProduct(Constants.ECOMMERCE_SEARCH_PRODUCT);

        searchResultSteps
                .verifySearchHeading(Constants.ECOMMERCE_SEARCH_PRODUCT)
                .openProduct(Constants.ECOMMERCE_SEARCH_PRODUCT);

        productSteps.addToCart(Constants.ECOMMERCE_SEARCH_PRODUCT);

        homeSteps.openCart();

        cartSteps
                .verifyProductRow(Constants.ECOMMERCE_SEARCH_PRODUCT)
                .removeProduct(Constants.ECOMMERCE_SEARCH_PRODUCT)
                .verifyProductRemoved(Constants.ECOMMERCE_SEARCH_PRODUCT);
    }
}