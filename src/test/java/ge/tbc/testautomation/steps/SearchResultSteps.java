package ge.tbc.testautomation.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.homework3.pages.SearchResultPage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SearchResultSteps {
    private final SearchResultPage searchResultPage;

    public SearchResultSteps(Page page) {
        this.searchResultPage = new SearchResultPage(page);
    }
    @Step("Open product: {productName}")
    public SearchResultSteps openProduct(String productName) {
        searchResultPage.getProductTitle(productName).click();
        return this;
    }
    @Step("Verify search results heading contains: {expectedHeading}")
    public SearchResultSteps verifySearchHeading(String productName) {
        assertThat(searchResultPage.getResultsHeading()).containsText(productName);
        return this;
    }
    @Step("Verify that product {productName} is present in the search results")
    public SearchResultSteps verifyProductInResults(String productName) {
        assertThat(searchResultPage.getProductTitle(productName)).not().hasCount(0);
        return this;
    }
    @Step("Verify that no-results message is visible")
    public SearchResultSteps verifyNoResultsMessageVisible() {
        assertThat(searchResultPage.getNoResultsMessage()).isVisible();
        return this;
    }
    @Step("Verify that search results contains zero product cards")
    public SearchResultSteps verifyNoProductCards() {
        assertThat(searchResultPage.getProductCards()).hasCount(0);
        return this;
    }
}
