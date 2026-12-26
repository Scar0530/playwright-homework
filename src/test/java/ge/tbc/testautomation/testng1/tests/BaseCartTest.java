package ge.tbc.testautomation.testng1.tests;

import com.microsoft.playwright.*;
import ge.tbc.testautomation.testng1.steps.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class BaseCartTest {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;

    protected HomeSteps homeSteps;
    protected SearchSteps searchSteps;
    protected ProductSteps productSteps;
    protected CartSteps cartSteps;

    @BeforeClass
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1920, 1080));
        Page page = context.newPage();

        homeSteps = new HomeSteps(page);
        searchSteps = new SearchSteps(page);
        productSteps = new ProductSteps(page);
        cartSteps = new CartSteps(page);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}