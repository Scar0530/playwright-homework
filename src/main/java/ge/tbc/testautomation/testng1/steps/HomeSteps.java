package ge.tbc.testautomation.testng1.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.testng1.data.Constants;
import ge.tbc.testautomation.testng1.pages.HomePage;
import io.qameta.allure.Step;

public class HomeSteps {
    private final Page page;
    private final HomePage homePage;

    public HomeSteps(Page page) {
        this.page = page;
        this.homePage = new HomePage(page);
    }

    @Step("Open the website")
    public HomeSteps openWebsite() {
        page.navigate(Constants.BASE_URL);
        return this;
    }

    @Step("Enter product name: {name}")
    public HomeSteps enterProductName(String name) {
        homePage.searchInput.fill(name);
        return this;
    }

    @Step("Click Search")
    public HomeSteps clickSearch() {
        homePage.searchButton.click();
        return this;
    }
}