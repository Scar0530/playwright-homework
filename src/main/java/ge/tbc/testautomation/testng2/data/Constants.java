package ge.tbc.testautomation.testng2.data;

public final class Constants {
    public static final String BASE_URL = "https://ecommerce-playground.lambdatest.io/";
    public static final String SHOP_BY_CATEGORY = "Shop by Category";
    public static final String CATEGORY = "Software";
    public static final String SORT_LABEL = "Sort By";
    public static final String SORT_OPTION = "Price (Low > High)";
    public static final String SORT_FIELD = "sort=p.price";
    public static final String SORT_ORDER = "order=ASC";
    public static final String SORT_URL_REGEX = "sort=p\\.price";
    public static final String CURRENT_PRICE = ".price-new";
    public static final String SELECTED_OPTION = "option:checked";
    public static final String SCREENSHOT_DIR = "target/screenshots/";
    public static final String SUCCESS_PROPERTY = "demo.successOnAttempt";
    public static final String SERVICE_UNAVAILABLE = "503 Service Unavailable";
    public static final String OK = "200 OK";
    public static final int MAX_RETRIES = 2;
    public static final String PRODUCT_CARD = ".product-thumb";
    public static final int MIN_PRODUCTS = 2;
    public static final String NO_OVERFLOW_SCRIPT = "() => document.documentElement.scrollWidth <= document.documentElement.clientWidth + 1";

    private Constants() {
    }
}