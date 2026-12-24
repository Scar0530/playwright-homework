package ge.tbc.testautomation.homework3.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CartPage {

    private final Locator cartHeading;
    private final Locator cartRows;
    private final Locator emptyCartMessage;

    public CartPage(Page page) {
        this.cartHeading = page.locator("#shopping-cart h1");
        this.cartRows = page.locator("#shopping-cart tbody tr");
        this.emptyCartMessage = page.getByText("Your shopping cart is empty!");
    }

    public Locator getCartHeading() {
        return cartHeading;
    }

    public Locator getCartRows() {
        return cartRows;
    }

    public Locator getEmptyCartMessage() {
        return emptyCartMessage;
    }

    public Locator getProductRow(String productName) {
        return cartRows.filter(new Locator.FilterOptions().setHasText(productName));
    }

    public Locator getQuantityInput(String productName) {
        return getProductRow(productName).locator("input[name='quantity']"
        );
    }

    public Locator getRemoveLink(String productName) {
        return getProductRow(productName).getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName("Remove")
        );
    }
}