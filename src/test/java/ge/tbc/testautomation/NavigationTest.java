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

            page.navigate(Constants.INTERNET_URL);

            page.navigate(Constants.LOGIN_URL);

            Assert.assertEquals(
                    page.url(),
                    Constants.LOGIN_URL
            );

            page.goBack();

            Assert.assertEquals(
                    page.url(),
                    Constants.INTERNET_URL
            );

            page.goForward();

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

