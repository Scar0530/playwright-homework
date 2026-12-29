package ge.tbc.testautomation.testng2.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.testng2.data.Constants;

public class HomePage {
    public final Locator shopByCategory;
    public final Locator menuCategoryLink;
    public final Locator categoryCard;

    public HomePage(Page page) {
        shopByCategory = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(Constants.SHOP_BY_CATEGORY)).filter(new Locator.FilterOptions().setVisible(true));
        menuCategoryLink = page.getByRole(AriaRole.NAVIGATION).getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName(Constants.CATEGORY)).filter(new Locator.FilterOptions().setVisible(true));
        categoryCard = page.getByRole(AriaRole.MAIN).getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName(Constants.CATEGORY));
    }
}