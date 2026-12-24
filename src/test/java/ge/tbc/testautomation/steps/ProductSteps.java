package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.homework3.pages.ProductPage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductSteps {
    private final ProductPage productPage;

    public ProductSteps(Page page){
        this.productPage = new ProductPage(page);
    }
    @Step("Verify that product name is {productName}")
    public ProductSteps verifyProductName(String productName) {
        assertThat(productPage.getProductHeading()).hasText(productName);
        return this;
    }
    @Step("Verify that product price is visible")
    public ProductSteps verifyProductPrice() {
        assertThat(productPage.getProductPrice()).isVisible();
        return this;
    }
    @Step("Verify add to cart button is visible and enabled")
    public ProductSteps verifyAddToCartButton(){
        assertThat(productPage.getAddToCartButton()).isVisible();
        assertThat(productPage.getAddToCartButton()).isEnabled();
        return this;
    }
    @Step("Add {productName} to cart")
    public ProductSteps addToCart(String productName){
        productPage.getAddToCartButton().click();
        return this;
    }
}
