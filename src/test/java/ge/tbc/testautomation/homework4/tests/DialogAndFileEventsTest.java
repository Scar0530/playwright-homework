package ge.tbc.testautomation.homework4.tests;

import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.homework4.steps.DialogAndFileEventsSteps;
import org.testng.annotations.Test;

import java.io.IOException;

public class DialogAndFileEventsTest extends BaseTest {

    @Test
    public void handleConfirmAndPromptDialogsTest() {

        new DialogAndFileEventsSteps(page).openAlertsPage(Constants.ALERTS_URL).dismissConfirmDialog().acceptConfirmDialog().acceptPromptDialog();
    }

    @Test
    public void downloadAndUploadSameFileTest() throws IOException {

        new DialogAndFileEventsSteps(page).openUploadDownloadPage(Constants.UPLOAD_DOWNLOAD_URL).downloadFile();
    }
}