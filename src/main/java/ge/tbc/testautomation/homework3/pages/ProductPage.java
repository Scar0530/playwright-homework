package ge.tbc.testautomation.homework3.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ProductPage {
    private final Locator productHeading;
    private final Locator productPrice;
    private final Locator addToCartButton;

    public ProductPage(Page page) {
        this.productHeading = page.locator("#content h1");
        this.productPrice = page.locator("#content h2 .price-new");
        this.addToCartButton = page.locator("#button-cart");
    }

    public Locator getProductHeading() {
        return productHeading;
    }
    public Locator getProductPrice() {
        return productPrice;
    }
    public Locator getAddToCartButton() {
        return addToCartButton;
    }
}
