package ge.tbc.testautomation.testng1.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.testng1.data.Constants;

public class CartPage {
    public final Locator rows;
    public final Locator productName;
    public final Locator quantityInput;
    public final Locator updateButton;
    public final Locator removeButton;
    public final Locator rowTotal;
    public final Locator emptyMessage;
    public final Locator updateMessage;

    public CartPage(Page page) {
        rows = page.getByRole(AriaRole.ROW).filter(new Locator.FilterOptions().setHas(page.getByRole(AriaRole.TEXTBOX)));
        productName = rows.getByRole(AriaRole.CELL).nth(1).getByRole(AriaRole.LINK);
        quantityInput = rows.getByRole(AriaRole.TEXTBOX);
        updateButton = rows.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(Constants.UPDATE_BUTTON));
        updateMessage = page.getByText(Constants.CART_UPDATED_MESSAGE);
        removeButton = rows.getByRole(AriaRole.LINK, new Locator.GetByRoleOptions().setName(Constants.REMOVE_BUTTON));
        rowTotal = rows.getByRole(AriaRole.CELL).last();
        emptyMessage = page.getByText(Constants.EMPTY_CART_MESSAGE).filter(new Locator.FilterOptions().setVisible(true));
    }
}