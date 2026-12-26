package ge.tbc.testautomation.testng1.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.testng1.data.Constants;
import ge.tbc.testautomation.testng1.pages.ProductPage;
import io.qameta.allure.Step;

import java.math.BigDecimal;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ProductSteps {
    private final ProductPage productPage;
    private String productName;

    public ProductSteps(Page page) {
        this.productPage = new ProductPage(page);
    }

    @Step("Verify product heading contains {name}")
    public ProductSteps verifyHeading(String name) {
        assertThat(productPage.heading).containsText(name);
        return this;
    }

    @Step("Read product name")
    public String readProductName() {
        assertThat(productPage.heading).isVisible();
        return productPage.heading.innerText().trim();
    }

    @Step("Read unit price")
    public BigDecimal readUnitPrice() {
        assertThat(productPage.unitPrice).isVisible();
        String price = productPage.unitPrice.innerText().replaceAll("[^0-9.]", "");
        return new BigDecimal(price);
    }

    @Step("Click Add To Cart")
    public ProductSteps clickAddToCart() {
        productPage.addToCartButton.click();
        return this;
    }

    @Step("Verify success notification for {productName}")
    public ProductSteps verifySuccessNotification(String productName) {
        assertThat(productPage.successNotification).containsText(String.format(Constants.SUCCESS_MESSAGE, productName));
        return this;
    }

    @Step("Open shopping cart")
    public ProductSteps openCart() {
        productPage.viewCartLink.click();
        return this;
    }
}