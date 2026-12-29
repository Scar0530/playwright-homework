package ge.tbc.testautomation.testng2.steps;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.testng2.data.Constants;
import ge.tbc.testautomation.testng2.pages.HomePage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HomeSteps {
    private final Page page;
    private final HomePage homePage;
    private boolean sideMenu;

    public HomeSteps(Page page) {
        this.page = page;
        this.homePage = new HomePage(page);
    }

    @Step("Open home page")
    public HomeSteps open() {
        page.navigate(Constants.BASE_URL);
        return this;
    }

    @Step("Open category menu if the layout has one")
    public HomeSteps openCategoryMenu() {
        assertThat(homePage.categoryCard).isVisible();
        sideMenu = homePage.shopByCategory.isVisible();
        if (sideMenu) {
            homePage.shopByCategory.hover();
        }
        return this;
    }

    @Step("Select category")
    public HomeSteps selectCategory() {
        if (sideMenu) {
            homePage.menuCategoryLink.click();
        } else {
            homePage.categoryCard.click();
        }
        return this;
    }
}