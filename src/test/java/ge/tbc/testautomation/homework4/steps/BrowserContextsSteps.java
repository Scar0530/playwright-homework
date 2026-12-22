package ge.tbc.testautomation.homework4.steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import ge.tbc.testautomation.homework4.pages.BrowserContextsPage;
import io.qameta.allure.Step;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BrowserContextsSteps {

    private final Page page;
    private final BrowserContextsPage browserContexts;
    private Page popup;

    public BrowserContextsSteps(Page page) {
        this.page = page;
        this.browserContexts = new BrowserContextsPage();
    }

    // Test 5

    @Step("Open Frames page")
    public BrowserContextsSteps openFramesPage(String url) {
        page.navigate(url);
        return this;
    }

    @Step("Verify heading inside both iframe documents")
    public BrowserContextsSteps verifyIframeHeadings() {

        Locator firstHeading = page.frameLocator(browserContexts.frame1)
                .locator(browserContexts.sampleHeading);

        Locator secondHeading = page.frameLocator(browserContexts.frame2)
                .locator(browserContexts.sampleHeading);

        assertThat(firstHeading).hasText("This is a sample page");
        assertThat(secondHeading).hasText("This is a sample page");

        return this;
    }

    @Step("Verify sample heading is not present in the parent page DOM")
    public BrowserContextsSteps verifyHeadingNotInParentPage() {

        Locator parentHeading = page.locator(browserContexts.sampleHeading);

        assertThat(parentHeading).hasCount(0);

        return this;
    }

    // Test 6

    @Step("Open Browser Windows page")
    public BrowserContextsSteps openBrowserWindowsPage(String url) {
        page.navigate(url);
        return this;
    }

    @Step("Click New Tab and capture the popup page")
    public BrowserContextsSteps openNewTab() {

        Locator newTabButton = page.locator(browserContexts.newTabButton);

        popup = page.waitForPopup(() -> newTabButton.click());

        return this;
    }

    @Step("Verify popup URL and heading")
    public BrowserContextsSteps verifyPopup() {

        Locator sampleHeading = popup.locator(browserContexts.sampleHeading);

        assertThat(popup).hasURL(Pattern.compile(".*/sample$"));
        assertThat(sampleHeading).hasText("This is a sample page");

        return this;
    }

    @Step("Close popup and verify original page remains open")
    public BrowserContextsSteps closePopupAndVerifyOriginalPage() {

        popup.close();

        Locator newTabButton = page.locator(browserContexts.newTabButton);

        org.assertj.core.api.Assertions.assertThat(page.isClosed()).isFalse();

        assertThat(newTabButton).isEnabled();

        org.assertj.core.api.Assertions.assertThat(page.context().pages()).hasSize(1).contains(page);

        return this;
    }
}