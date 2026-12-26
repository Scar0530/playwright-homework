package ge.tbc.testautomation.testng1.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.testng1.data.Constants;

public class HomePage {
    public final Locator searchInput;
    public final Locator searchButton;

    public HomePage(Page page) {
        searchInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(Constants.SEARCH_PLACEHOLDER)).filter(new Locator.FilterOptions().setVisible(true));
        searchButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(Constants.SEARCH_BUTTON)).filter(new Locator.FilterOptions().setVisible(true));
    }
}