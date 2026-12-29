package ge.tbc.testautomation.homework5.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.homework5.pages.TbcHomePage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TbcHomePageSteps {

    private final Page page;
    private final TbcHomePage tbcPage = new TbcHomePage();

    public TbcHomePageSteps(Page page) {
        this.page = page;
    }

    @Step("Open TBC homepage: {url}")
    public TbcHomePageSteps openPage(String url) {
        page.navigate(url);
        return this;
    }

    @Step("Verify mocked text is visible: {text}")
    public TbcHomePageSteps verifyText(String text) {
        assertThat(page.getByText(text, new Page.GetByTextOptions().setExact(true))).isVisible();
        return this;
    }

    @Step("Verify original heading remains visible: {heading}")
    public TbcHomePageSteps verifyHeading(String heading) {
        assertThat(page.getByText(heading, new Page.GetByTextOptions().setExact(true))).isVisible();
        return this;
    }
}