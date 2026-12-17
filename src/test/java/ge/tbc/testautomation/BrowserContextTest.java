package ge.tbc.testautomation;

import com.microsoft.playwright.*;
import ge.tbc.testautomation.data.Constants;
import org.testng.Assert;
import org.testng.annotations.Test;

    public class BrowserContextTest {

        @Test
        public void multipleContextsTest() {


            Playwright playwright = Playwright.create();

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(200)
                            .setArgs(java.util.Arrays.asList("--window-size=1280,800"))
            );

            BrowserContext context1 = browser.newContext();
            BrowserContext context2 = browser.newContext();

            try {
                Page page1 = context1.newPage();
                Page page2 = context2.newPage();

                page1.navigate(Constants.EXAMPLE_URL);
                page2.navigate(Constants.EXAMPLE_URL);

                Assert.assertEquals(page1.title(), Constants.EXAMPLE_TITLE);
                Assert.assertEquals(page2.title(), Constants.EXAMPLE_TITLE);

                Assert.assertNotSame(page1.context(), page2.context());

            } finally {
                context1.close();
                context2.close();
                browser.close();
                playwright.close();
            }
        }
        }

