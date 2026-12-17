package ge.tbc.testautomation;

import com.microsoft.playwright.*;
import ge.tbc.testautomation.data.Constants;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import javax.naming.Context;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;


    @BeforeClass
    public void setUp() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
        );
    }

    @BeforeMethod
    public void setUpMethod() {
        context = browser.newContext();
        page = context.newPage();

        page.navigate(Constants.DEMOQA_URL);
    }

    @AfterMethod
    public void tearDownMethod() {
        if (page != null) {
            page.close();
        }

        if (context != null) {
            context.close();
        }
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