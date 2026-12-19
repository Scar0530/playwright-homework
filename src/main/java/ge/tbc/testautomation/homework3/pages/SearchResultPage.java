package ge.tbc.testautomation.homework3.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class SearchResultPage {

    private final Locator resultsHeading;
    private final Locator resultsArea;
    private final Locator productCards;
    private final Locator noResultsMessage;
    private final Page page;

    public SearchResultPage(Page page) {
        this.page = page;
        this.resultsHeading = page.locator("#content h1");
        this.resultsArea = page.locator("#products-list");
        this.productCards = page.locator(".product-thumb");
        this.noResultsMessage = page.getByText(
                "There is no product that matches the search criteria."
        );
    }
    public Locator getResultsHeading() {
        return resultsHeading;
    }

    public Locator getResultsArea() {
        return resultsArea;
    }

    public Locator getProductCards() {
        return productCards;
    }

    public Locator getProductTitle(String productName) {
        return productCards
                .locator("h4.title a")
                .getByText(
                        productName,
                        new Locator.GetByTextOptions().setExact(true)
                )
                .first();
    }
    public Locator getNoResultsMessage() {
        return noResultsMessage;
    }
}
