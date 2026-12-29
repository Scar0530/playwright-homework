package ge.tbc.testautomation.testng2.tests;

import ge.tbc.testautomation.testng2.catalog.TemporaryFailureRetry;
import ge.tbc.testautomation.testng2.steps.CatalogSteps;
import org.testng.annotations.Test;

public class CatalogRetryTest {
    private final CatalogSteps catalogSteps = new CatalogSteps();

    @Test(retryAnalyzer = TemporaryFailureRetry.class)
    public void catalogLoadsAfterTemporaryFailure() {
        catalogSteps.loadCatalog().verifyProductCount().verifyPrices();
    }
}