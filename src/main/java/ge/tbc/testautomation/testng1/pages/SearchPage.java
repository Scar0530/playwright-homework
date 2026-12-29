package ge.tbc.testautomation.testng1.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.testng1.data.Constants;

public class SearchPage {
    public final Locator heading;
    public final Locator product;

    public SearchPage(Page page) {
        heading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(1));
        product = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(4)).getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName(Constants.PRODUCT_NAME).setExact(true)).nth(Constants.PRODUCT_INDEX);
    }
}