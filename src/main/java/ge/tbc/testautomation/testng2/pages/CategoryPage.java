package ge.tbc.testautomation.testng2.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.testng2.data.Constants;

public class CategoryPage {
    public final Locator heading;
    public final Locator cards;
    public final Locator names;
    public final Locator prices;
    public final Locator sortSelect;
    public final Locator selectedSort;

    public CategoryPage(Page page) {
        heading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(Constants.CATEGORY).setLevel(1));
        cards = page.locator(Constants.PRODUCT_CARD).filter(new Locator.FilterOptions().setVisible(true));
        names = cards.getByRole(AriaRole.HEADING, new Locator.GetByRoleOptions().setLevel(4));
        prices = cards.locator(Constants.CURRENT_PRICE);
        sortSelect = page.getByLabel(Constants.SORT_LABEL).filter(new Locator.FilterOptions().setVisible(true));
        selectedSort = sortSelect.locator(Constants.SELECTED_OPTION);
    }
}