package ge.tbc.testautomation.testng2.steps;

import ge.tbc.testautomation.testng2.catalog.CatalogService;
import ge.tbc.testautomation.testng2.catalog.Product;
import io.qameta.allure.Step;
import org.testng.Assert;

import java.util.List;

public class CatalogSteps {
    private final CatalogService service = new CatalogService();
    private List<Product> products;

    @Step("Load catalog")
    public CatalogSteps loadCatalog() {
        products = service.getProducts();
        return this;
    }

    @Step("Verify catalog has at least two products")
    public CatalogSteps verifyProductCount() {
        Assert.assertTrue(products.size() >= 2, "Catalog has fewer than two products");
        return this;
    }

    @Step("Verify prices are positive")
    public CatalogSteps verifyPrices() {
        products.forEach(product -> Assert.assertTrue(product.price() > 0, "Invalid price: " + product.name()));
        return this;
    }
}