package ge.tbc.testautomation.testng2.catalog;

import ge.tbc.testautomation.testng2.data.Constants;

import java.util.List;

public class CatalogService {
    private final int successOnAttempt = Integer.getInteger(Constants.SUCCESS_PROPERTY, 1);
    private int attempt;

    public List<Product> getProducts() {
        attempt++;
        if (attempt < successOnAttempt) {
            System.out.println("Attempt " + attempt + ": " + Constants.SERVICE_UNAVAILABLE);
            throw new CatalogUnavailableException(Constants.SERVICE_UNAVAILABLE);
        }
        System.out.println("Attempt " + attempt + ": " + Constants.OK);
        return List.of(new Product("Laptop", 1500.0), new Product("Phone", 800.0));
    }
}
