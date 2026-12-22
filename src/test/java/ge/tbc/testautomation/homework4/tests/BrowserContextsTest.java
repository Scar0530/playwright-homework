package ge.tbc.testautomation.homework4.tests;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.homework4.steps.BrowserContextsSteps;
import org.testng.annotations.Test;

public class BrowserContextsTest extends BaseTest {

    @Test
    public void twoIframeDocumentsTest() {

        new BrowserContextsSteps(page).openFramesPage(Constants.FRAMES_URL).verifyIframeHeadings().verifyHeadingNotInParentPage();
    }

    @Test
    public void openPopupAndReturnToOriginalPageTest() {

        new BrowserContextsSteps(page).openBrowserWindowsPage(Constants.BROWSER_WINDOWS_URL).openNewTab().verifyPopup().closePopupAndVerifyOriginalPage();
    }
}