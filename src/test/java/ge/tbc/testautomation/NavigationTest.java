package ge.tbc.testautomation;
import com.microsoft.playwright.*;
import ge.tbc.testautomation.data.Constants;
import org.testng.Assert;
import org.testng.annotations.*;

    public class NavigationTest {

        private Playwright playwright;
        private Browser browser;
        private Page page;

        @BeforeClass
        public void setUp() {

            playwright = Playwright.create();

            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
            );

            page = browser.newPage();
        }

        @Test
        public void navigationTest() {

            // Navigate to homepage
            page.navigate(Constants.INTERNET_URL);

            // Navigate directly to login page
            page.navigate(Constants.LOGIN_URL);

            // Verify login URL
            Assert.assertEquals(
                    page.url(),
                    Constants.LOGIN_URL
            );

            // Browser Back action
            page.goBack();

            // Verify homepage URL
            Assert.assertEquals(
                    page.url(),
                    Constants.INTERNET_URL
            );

            // Browser Forward action
            page.goForward();

            // Verify login URL again
            Assert.assertEquals(
                    page.url(),
                    Constants.LOGIN_URL
            );
        }

        @AfterClass
        public void tearDown() {

            if (page != null) {
                page.close();
            }

            if (browser != null) {
                browser.close();
            }

            if (playwright != null) {
                playwright.close();
            }
        }
    }

