package ge.tbc.testautomation.homework3.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class HomePage {

    private final Locator searchField;
    private final Locator searchButton;

    public HomePage(Page page){
        this.searchField = page.getByPlaceholder("Search for products");
        this.searchButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search"));
    }

    public Locator getSearchField() {
        return searchField;
    }

    public Locator getSearchButton() {
        return searchButton;
    }
}
