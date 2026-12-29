package ge.tbc.testautomation.testng2.steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;
import ge.tbc.testautomation.testng2.data.Constants;
import ge.tbc.testautomation.testng2.pages.CategoryPage;
import io.qameta.allure.Step;
import org.testng.Assert;

import java.math.BigDecimal;
import java.nio.file.Paths;
import java.util.List;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CategorySteps {
    private final Page page;
    private final CategoryPage categoryPage;

    public CategorySteps(Page page) {
        this.page = page;
        this.categoryPage = new CategoryPage(page);
    }

    @Step("Verify category heading")
    public CategorySteps verifyHeading() {
        assertThat(categoryPage.heading).isVisible();
        return this;
    }

    @Step("Verify at least two product cards are visible")
    public CategorySteps verifyCardsVisible() {
        verifyAtLeastTwo(categoryPage.cards);
        return this;
    }

    @Step("Verify product names are visible")
    public CategorySteps verifyNames() {
        verifyAtLeastTwo(categoryPage.names);
        return this;
    }

    @Step("Verify product prices are visible")
    public CategorySteps verifyPrices() {
        verifyAtLeastTwo(categoryPage.prices);
        return this;
    }

    @Step("Select price sorting")
    public CategorySteps sortByPrice() {
        page.waitForResponse(
                response -> response.url().contains(Constants.SORT_FIELD)
                        && response.url().contains(Constants.SORT_ORDER),
                () -> categoryPage.sortSelect.selectOption(
                        new SelectOption().setLabel(Constants.SORT_OPTION)));
        return this;
    }

    @Step("Verify sorted page is opened")
    public CategorySteps verifySortedPage() {
        assertThat(page).hasURL(Pattern.compile(Constants.SORT_URL_REGEX));
        return this;
    }

    @Step("Verify selected sort mode")
    public CategorySteps verifySelectedSort() {
        assertThat(categoryPage.selectedSort).hasText(Constants.SORT_OPTION);
        return this;
    }

    @Step("Verify prices are ordered low to high")
    public CategorySteps verifyPriceOrder() {
        List<BigDecimal> actual = categoryPage.prices.allInnerTexts().stream()
                .map(text -> new BigDecimal(text.replaceAll("[^0-9.]", "")))
                .toList();
        List<BigDecimal> expected = actual.stream().sorted().toList();
        Assert.assertTrue(actual.size() >= Constants.MIN_PRODUCTS, "Fewer than two prices");
        Assert.assertEquals(actual, expected, "Products are not sorted by price");
        return this;
    }

    @Step("Verify page has no horizontal overflow")
    public CategorySteps verifyNoOverflow() {
        boolean fits = (boolean) page.evaluate(Constants.NO_OVERFLOW_SCRIPT);
        Assert.assertTrue(fits, "Page overflows horizontally");
        return this;
    }

    @Step("Take screenshot: {name}")
    public CategorySteps takeScreenshot(String name) {
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(Constants.SCREENSHOT_DIR + name + ".png")));
        return this;
    }

    private void verifyAtLeastTwo(Locator elements) {
        assertThat(elements).not().hasCount(0);
        assertThat(elements).not().hasCount(1);
    }
}