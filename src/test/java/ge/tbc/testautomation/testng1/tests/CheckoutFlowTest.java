package ge.tbc.testautomation.testng1.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class CheckoutFlowTest {
    private static final String ITEM = "Phone";
    private static final double PRICE = 800.0;

    private final int stock = Boolean.getBoolean("demo.outOfStock") ? 0 : 5;
    private final List<String> cart = new ArrayList<>();

    @Test(groups = "preflight")
    public void checkStock() {
        Assert.assertTrue(stock > 0, "Item is out of stock");
    }

    @Test(groups = "preflight")
    public void checkPrice() {
        Assert.assertTrue(PRICE > 0, "Price must be positive");
    }

    @Test(dependsOnGroups = "preflight")
    public void addToCart() {
        cart.add(ITEM);
        Assert.assertEquals(cart.size(), 1);
    }

    @Test(dependsOnMethods = "addToCart")
    public void viewCart() {
        Assert.assertTrue(cart.contains(ITEM));
    }

    @Test(dependsOnMethods = "viewCart", alwaysRun = true)
    public void printSummary() {
        System.out.println("Cart count: " + cart.size());
    }
}