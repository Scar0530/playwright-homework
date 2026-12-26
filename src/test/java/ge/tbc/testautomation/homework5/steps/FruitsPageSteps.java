package ge.tbc.testautomation.homework5.steps;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.homework5.pages.FruitsPage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FruitsPageSteps {

    private final Page page;
    private final FruitsPage fruitsPage = new FruitsPage();

    public FruitsPageSteps(Page page) {
        this.page = page;
    }

    @Step("Open Fruits Demo: {url}")
    public FruitsPageSteps openPage(String url) {
        page.navigate(url);
        return this;
    }

    @Step("Verify exactly two fruits appear in the correct order")
    public FruitsPageSteps verifyMangoAndKiwi() {

        assertThat(page.getByRole(AriaRole.LISTITEM)).hasCount(2);

        assertThat(page.getByRole(AriaRole.LISTITEM)).containsText(new String[]{"Mango", "Kiwi"});

        return this;
    }

    @Step("Verify modified fruit and original fruit are visible")
    public FruitsPageSteps verifyModifiedFruit(String originalFruit) {

        assertThat(page.getByText("Classroom Fruit", new Page.GetByTextOptions().setExact(true))).isVisible();

        assertThat(page.getByText(originalFruit, new Page.GetByTextOptions().setExact(true))).isVisible();

        return this;
    }

    @Step("Verify fruits list is empty")
    public FruitsPageSteps verifyFruitListEmpty() {
        assertThat(page.locator(FruitsPage.fruitItems)).hasCount(0);
        return this;
    }

    @Step("Verify page body is visible")
    public FruitsPageSteps verifyPageBody() {

        assertThat(page.locator(fruitsPage.body)).isVisible();

        return this;
    }
}