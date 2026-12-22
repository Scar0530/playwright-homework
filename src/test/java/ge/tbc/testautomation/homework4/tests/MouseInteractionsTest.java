
package ge.tbc.testautomation.homework4.tests;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.homework4.steps.MouseInteractionsSteps;
import org.testng.annotations.Test;

public class MouseInteractionsTest extends BaseTest {

    @Test
    public void doubleClickAndRightClickTest() {

        MouseInteractionsSteps mouseSteps = new MouseInteractionsSteps(page);

        mouseSteps.openButtonsPage(Constants.BUTTONS_URL).doubleClickButton().verifyDoubleClickMessageOnly().rightClickButton().verifyBothMessages();
    }

    @Test
    public void dragAndDropTest() {

        MouseInteractionsSteps mouseSteps = new MouseInteractionsSteps(page);

        mouseSteps.openDroppablePage(Constants.DROPPABLE_URL).selectSimpleTab().verifyInitialDropTarget().dragElementToTarget();
    }
}
