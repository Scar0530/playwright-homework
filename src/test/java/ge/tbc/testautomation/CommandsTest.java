package ge.tbc.testautomation;

import com.microsoft.playwright.*;
import ge.tbc.testautomation.data.Constants;
import org.testng.Assert;
import org.testng.annotations.*;

    public class CommandsTest {

        private Playwright playwright;
        private Browser browser;
        private Page page;

        @BeforeClass
        public void setUp() {

            playwright = Playwright.create();

            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(200)
                            .setArgs(
                                    java.util.List.of("--window-size=1280,800")
                            )
            );
        }

        @BeforeMethod
        public void createPage() {
            page = browser.newPage();
        }

        @AfterMethod
        public void closePage() {
            if (page != null) {
                page.close();
                page = null;
            }
        }

        @Test
        public void pageTitleTest() {

            page.navigate(Constants.PRACTICE_URL);

            String actualTitle = page.title();

            Assert.assertTrue(
                    actualTitle.contains(Constants.PAGE_TITLE),
                    "Page title does not contain the expected text!"
            );
        }

        @Test
        public void searchTest() {

            page.navigate(Constants.PRACTICE_URL);

            // Enter Pliers in the search field
            page.locator("[data-test='search-input']")
                    .fill(Constants.SEARCH_TEXT);

            // Click the Search button
            page.locator("[data-test='search-submit']")
                    .click();

            // Count matching products
            Locator products = page.locator("[data-test='product-name']");

            products.first().waitFor();

            int productCount = products.count();

            Assert.assertTrue(
                    productCount > 0,
                    "No matching products were found!"
            );
        }

        @AfterClass
        public void tearDown() {

            if (browser != null) {
                browser.close();
            }

            if (playwright != null) {
                playwright.close();
            }
        }
    }

