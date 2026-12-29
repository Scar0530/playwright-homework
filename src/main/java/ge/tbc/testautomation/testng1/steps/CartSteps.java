package ge.tbc.testautomation.testng1.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.testng1.pages.CartPage;
import io.qameta.allure.Step;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CartSteps {
    private final Page page;
    private final CartPage cartPage;

    public CartSteps(Page page) {
        this.page = page;
        this.cartPage = new CartPage(page);
    }

    @Step("Verify cart page is opened")
    public CartSteps verifyCartOpened() {
        assertThat(page).hasURL(Pattern.compile("route=checkout/cart"));
        return this;
    }

    @Step("Verify cart has one product row")
    public CartSteps verifySingleRow() {
        assertThat(cartPage.rows).hasCount(1);
        return this;
    }

    @Step("Verify product name: {name}")
    public CartSteps verifyProductName(String name) {
        assertThat(cartPage.productName).hasText(name);
        return this;
    }

    @Step("Verify quantity: {quantity}")
    public CartSteps verifyQuantity(String quantity) {
        assertThat(cartPage.quantityInput).hasValue(quantity);
        return this;
    }

    @Step("Reload the page")
    public CartSteps reload() {
        page.reload();
        return this;
    }

    @Step("Enter quantity: {quantity}")
    public CartSteps enterQuantity(int quantity) {
        cartPage.quantityInput.fill(String.valueOf(quantity));
        return this;
    }

    @Step("Click Update")
    public CartSteps clickUpdate() {
        cartPage.updateButton.click();
        return this;
    }

    @Step("Verify cart is updated")
    public CartSteps verifyCartUpdated() {
        assertThat(cartPage.updateMessage).isVisible();
        return this;
    }

    @Step("Click Remove")
    public CartSteps clickRemove() {
        cartPage.removeButton.click();
        return this;
    }

    @Step("Verify product row is removed")
    public CartSteps verifyRowRemoved() {
        assertThat(cartPage.rows).hasCount(0);
        return this;
    }

    @Step("Verify empty cart message")
    public CartSteps verifyEmptyMessage() {
        assertThat(cartPage.emptyMessage).isVisible();
        return this;
    }

    @Step("Verify row total")
    public CartSteps verifyRowTotal(BigDecimal unitPrice, int quantity) {
        BigDecimal total = unitPrice.multiply(BigDecimal.valueOf(quantity));
        assertThat(cartPage.rowTotal).hasText("$" + total);
        return this;
    }
}