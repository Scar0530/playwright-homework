package ge.tbc.testautomation.testng1.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.testng1.data.Constants;

import java.util.regex.Pattern;

public class ProductPage {
    public final Locator heading;
    public final Locator unitPrice;
    public final Locator addToCartButton;
    public final Locator successNotification;
    public final Locator viewCartLink;

    public ProductPage(Page page) {
        heading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(1));
        addToCartButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(Constants.ADD_TO_CART_BUTTON).setExact(true)).filter(new Locator.FilterOptions().setVisible(true));
        successNotification = page.getByText(Constants.PRODUCT_ADDED_MESSAGE);
        viewCartLink = successNotification.getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName(Constants.VIEW_CART));
        unitPrice = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setLevel(2).setName(Constants.CURRENCY_SYMBOL)).filter(new Locator.FilterOptions().setVisible(true));
    }
}