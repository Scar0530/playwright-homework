package ge.tbc.testautomation.testng1.tests;

import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class CatalogGroupsTest {
    private final Map<String, Double> catalog = Map.of("Laptop", 1500.0, "Phone", 800.0);

    @BeforeTest(alwaysRun = true)
    public void logTestName(ITestContext context) {
        System.out.println("BeforeTest: " + context.getCurrentXmlTest().getName());
    }

    @BeforeMethod(alwaysRun = true)
    public void logStart(Method method) {
        System.out.println("BeforeMethod: " + method.getName());
    }

    @AfterMethod(alwaysRun = true)
    public void logEnd(Method method) {
        System.out.println("AfterMethod: " + method.getName());
    }

    @Test(groups = {"smoke", "regression"})
    public void catalogAvailability() {
        Assert.assertFalse(catalog.isEmpty(), "Catalog is empty");
    }

    @Test(groups = "regression")
    public void productPrices() {
        catalog.forEach((name, price) -> Assert.assertTrue(price > 0, "Invalid price: " + name));
    }

    @Test(groups = {"smoke", "regression", "slow"})
    public void catalogExport() {
        List<String> exported = Arrays.asList(String.join("\n", catalog.keySet()).split("\n"));
        Assert.assertEquals(exported.size(), catalog.size());
        catalog.keySet().forEach(name ->
                Assert.assertEquals(Collections.frequency(exported, name), 1, name));
    }
}