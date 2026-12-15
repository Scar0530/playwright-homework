package ge.tbc.testautomation;

import com.microsoft.playwright.*;
import ge.tbc.testautomation.data.Constants;
import org.testng.Assert;
import org.testng.annotations.Test;

    public class BrowserContextTest {

        @Test
        public void multipleContextsTest() {

            Playwright playwright = null;
            Browser browser = null;
            BrowserContext context1 = null;
            BrowserContext context2 = null;

            try {

                // Initialize Playwright
                playwright = Playwright.create();

                // Launch one Chromium browser
                browser = playwright.chromium().launch(
                        new BrowserType.LaunchOptions()
                                .setHeadless(false)
                );

                // Create two separate BrowserContexts
                context1 = browser.newContext();
                context2 = browser.newContext();

                // Create one Page in each Context
                Page page1 = context1.newPage();
                Page page2 = context2.newPage();

                // Navigate both Pages
                page1.navigate(Constants.EXAMPLE_URL);
                page2.navigate(Constants.EXAMPLE_URL);

                // Verify both page titles
                Assert.assertEquals(
                        page1.title(),
                        Constants.EXAMPLE_TITLE
                );

                Assert.assertEquals(
                        page2.title(),
                        Constants.EXAMPLE_TITLE
                );

                // Verify that Pages belong to different Contexts
                Assert.assertNotSame(
                        page1.context(),
                        page2.context(),
                        "Both Pages belong to the same BrowserContext!"
                );

            } finally {

                // Close both Contexts and Browser
                if (context1 != null) {
                    context1.close();
                }

                if (context2 != null) {
                    context2.close();
                }

                if (browser != null) {
                    browser.close();
                }

                if (playwright != null) {
                    playwright.close();
                }
            }
        }
    }

