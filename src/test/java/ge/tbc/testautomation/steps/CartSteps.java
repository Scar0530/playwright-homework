package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.homework3.pages.CartPage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class CartSteps {
    private final CartPage cartPage;

    public  CartSteps(Page page){
        this.cartPage = new CartPage(page);
    }
    @Step("Verify that {productName} is in the cart")
    public CartSteps verifyProductRow(String productName){
        assertThat(cartPage.getProductRow(productName)).isVisible();
        return this;
    }
    @Step("Verify product quantity is {quantity}")
    public CartSteps verifyProductQuantity(String productName, String quantity){
        assertThat(cartPage.getQuantityInput(productName)).hasValue(quantity);
        return this;
    }
    @Step("Remove product {productName} from the cart")
        public CartSteps removeProduct(String productName){
        cartPage.getRemoveLink(productName).click();
        return this;
    }
    @Step("Verify product {productName} was removed and cart is empty")
    public CartSteps verifyProductRemoved(String productName){
        assertThat(cartPage.getEmptyCartMessage()).isVisible();
        assertThat(cartPage.getProductRow(productName)).hasCount(0);
        return this;
    }
}
