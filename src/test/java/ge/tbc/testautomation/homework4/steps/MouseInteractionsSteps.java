package ge.tbc.testautomation.homework4.steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.MouseButton;
import ge.tbc.testautomation.homework4.pages.MouseInteractionsPage;
import io.qameta.allure.Step;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MouseInteractionsSteps {

    private final Page page;
    private final MouseInteractionsPage mouse;

    public MouseInteractionsSteps(Page page) {
        this.page = page;
        this.mouse = new MouseInteractionsPage(page);
    }

    @Step("Open Buttons page")
    public MouseInteractionsSteps openButtonsPage(String url) {
        page.navigate(url);
        return this;
    }

    @Step("Double-click Double Click Me button")
    public MouseInteractionsSteps doubleClickButton() {
        page.locator(mouse.doubleClickButton).dblclick();

        return this;
    }

    @Step("Verify double-click message is visible and right-click message is not visible")
    public MouseInteractionsSteps verifyDoubleClickMessageOnly() {
        assertThat(page.locator(mouse.doubleClickMessage)).isVisible();

        assertThat(page.locator(mouse.rightClickMessage)).not().isVisible();

        return this;
    }

    @Step("Right-click Right Click Me button")
    public MouseInteractionsSteps rightClickButton() {
        page.locator(mouse.rightClickButton).click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));

        return this;
    }

    @Step("Verify both mouse interaction messages are visible")
    public MouseInteractionsSteps verifyBothMessages() {
        assertThat(page.locator(mouse.doubleClickMessage)).isVisible();

        assertThat(page.locator(mouse.rightClickMessage)).isVisible();

        return this;
    }

    @Step("Open Droppable page")
    public MouseInteractionsSteps openDroppablePage(String url) {
        page.navigate(url);
        return this;
    }

    @Step("Select Simple tab")
    public MouseInteractionsSteps selectSimpleTab() {
        page.locator(mouse.simpleTab).click();

        return this;
    }

    @Step("Verify drop target initially displays Drop Here")
    public MouseInteractionsSteps verifyInitialDropTarget() {
        Locator simpleSection = page.locator(mouse.simpleSection);
        Locator dropTarget = simpleSection.locator(mouse.dropTarget);

        assertThat(dropTarget).hasText("Drop Here");

        return this;
    }

    @Step("Drag Drag Me element to the drop target")
    public MouseInteractionsSteps dragElementToTarget() {
        Locator simpleSection = page.locator(mouse.simpleSection);

        Locator dragElement = simpleSection.locator(mouse.dragElement);
        Locator dropTarget = simpleSection.locator(mouse.dropTarget);

        assertThat(dropTarget).hasClass(Pattern.compile(".*ui-droppable.*"));

        dragElement.dragTo(dropTarget);

        assertThat(dropTarget).hasText("Dropped!");

        return this;
    }
}