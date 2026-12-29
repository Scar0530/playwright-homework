package ge.tbc.testautomation.testng2.tests;

import com.microsoft.playwright.*;
import ge.tbc.testautomation.testng2.factory.BrowserFactory;
import ge.tbc.testautomation.testng2.factory.DeviceFactory;
import ge.tbc.testautomation.testng2.steps.CategorySteps;
import ge.tbc.testautomation.testng2.steps.HomeSteps;
import org.testng.annotations.*;

// Zephyr key: MSP-T27
// Zephyr Link: https://mamukakhalichashvili.atlassian.net/jira/software/projects/MSP/apps/3feb7ced-1450-4676-aded-099c99bf534b/2baaeb69-15ac-4955-8eb6-e346aa1567aa#/v2/testCase/MSP-T27?projectId=10034
public class CategorySortingScenarioTest {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private HomeSteps homeSteps;
    private CategorySteps categorySteps;
    private String configuration;

    @Parameters({"browser", "profile"})
    @BeforeClass
    public void setUp(@Optional("chromium") String browserName, @Optional("desktop") String profile) {
        playwright = Playwright.create();
        browser = BrowserFactory.create(playwright, browserName);
        context = browser.newContext(DeviceFactory.create(profile, browserName));
        Page page = context.newPage();
        homeSteps = new HomeSteps(page);
        categorySteps = new CategorySteps(page);
        configuration = browserName + "-" + profile;
    }

    @Test(description = "Zephyr step 1: Browse Software category")
    public void browseSoftwareCategory() {
        log("Step 1");
        homeSteps.open().openCategoryMenu().selectCategory();
        categorySteps.verifyHeading().verifyCardsVisible().verifyNames().verifyPrices().verifyNoOverflow();
    }

    @Test(description = "Zephyr step 2: Sort by price low to high", dependsOnMethods = "browseSoftwareCategory")
    public void sortByPriceLowToHigh() {
        log("Step 2");
        categorySteps.sortByPrice().verifySortedPage().verifySelectedSort().verifyCardsVisible().verifyPriceOrder().verifyNoOverflow().takeScreenshot(configuration);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    private void log(String step) {
        System.out.println(step + " | " + configuration);
    }
}