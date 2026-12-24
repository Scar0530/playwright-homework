    package ge.tbc.testautomation.steps;

    import com.microsoft.playwright.Page;
    import ge.tbc.testautomation.data.Constants;
    import ge.tbc.testautomation.homework3.pages.HomePage;
    import io.qameta.allure.Step;

    public class HomeSteps {
        private final Page page;
        private final HomePage homepage;

        public HomeSteps(Page page) {
            this.page = page;
            this.homepage = new HomePage(page);
        }

        @Step("Open the e-commerce store")
        public HomeSteps openStore() {
            page.navigate(Constants.ECOMMERCE_URL);
            return this;
        }
        @Step("Search for product: {productName}")
        public HomeSteps searchForProduct(String productName) {
            homepage.getSearchField().fill(productName);
            homepage.getSearchButton().click();
            return this;
    }
        @Step("Open shopping cart")
        public HomeSteps openCart() {
            page.navigate(Constants.ECOMMERCE_URL + "index.php?route=checkout/cart");
            return this;
        }
    }
