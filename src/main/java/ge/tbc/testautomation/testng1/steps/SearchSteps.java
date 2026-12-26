package ge.tbc.testautomation.testng1.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.testng1.pages.SearchPage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SearchSteps {
    private final SearchPage searchPage;

    public SearchSteps(Page page) {
        this.searchPage = new SearchPage(page);
    }

    @Step("Verify search heading contains {name}")
    public SearchSteps verifyHeading(String name) {
        assertThat(searchPage.heading).containsText(name);
        return this;
    }

    @Step("Verify matching product is displayed")
    public SearchSteps verifyProductVisible() {
        assertThat(searchPage.product).isVisible();
        return this;
    }

    @Step("Select the product")
    public SearchSteps selectProduct() {
        searchPage.product.click();
        return this;
    }
}