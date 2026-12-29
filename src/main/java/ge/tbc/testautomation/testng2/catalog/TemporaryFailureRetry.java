package ge.tbc.testautomation.testng2.catalog;

import ge.tbc.testautomation.testng2.data.Constants;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class TemporaryFailureRetry implements IRetryAnalyzer {
    private int retries;

    @Override
    public boolean retry(ITestResult result) {
        boolean shouldRetry = result.getThrowable() instanceof CatalogUnavailableException && retries < Constants.MAX_RETRIES;
        if (shouldRetry) {
            retries++;
        }
        System.out.println("Retry decision: " + shouldRetry + ", retries used: " + retries);
        return shouldRetry;
    }
}