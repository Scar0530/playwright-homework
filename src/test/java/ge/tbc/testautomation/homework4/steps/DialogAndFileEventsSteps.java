package ge.tbc.testautomation.homework4.steps;

import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import ge.tbc.testautomation.homework4.pages.DialogAndFileEventsPage;
import io.qameta.allure.Step;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DialogAndFileEventsSteps {

    private final Page page;
    private final DialogAndFileEventsPage dialogPage;

    public DialogAndFileEventsSteps(Page page) {
        this.page = page;
        this.dialogPage = new DialogAndFileEventsPage();
    }

    // Test 7

    @Step("Open Alerts page")
    public DialogAndFileEventsSteps openAlertsPage(String url) {
        page.navigate(url);
        return this;
    }

    @Step("Dismiss Confirm dialog and verify Cancel result")
    public DialogAndFileEventsSteps dismissConfirmDialog() {

        page.onceDialog(dialog -> dialog.dismiss());

        page.locator(dialogPage.confirmButton).click();

        assertThat(page.locator(dialogPage.confirmResult))
                .hasText("You selected Cancel");

        return this;
    }

    @Step("Accept Confirm dialog and verify Ok result")
    public DialogAndFileEventsSteps acceptConfirmDialog() {

        page.onceDialog(dialog -> dialog.accept());

        page.locator(dialogPage.confirmButton).click();

        assertThat(page.locator(dialogPage.confirmResult))
                .hasText("You selected Ok");

        return this;
    }

    @Step("Accept Prompt dialog with Mia and verify result")
    public DialogAndFileEventsSteps acceptPromptDialog() {

        page.onceDialog(dialog -> dialog.accept("Mia"));

        page.locator(dialogPage.promptButton).click();

        assertThat(page.locator(dialogPage.promptResult))
                .hasText("You entered Mia");

        return this;
    }

    // Test 8

    @Step("Open Upload and Download page")
    public DialogAndFileEventsSteps openUploadDownloadPage(String url) {
        page.navigate(url);
        return this;
    }

    @Step("Download sample file and verify its filename")
    public DialogAndFileEventsSteps downloadFile() throws IOException {

        Locator downloadButton = page.locator(dialogPage.downloadButton);

        Download download = page.waitForDownload(() -> downloadButton.click());

        String fileName = download.suggestedFilename();

        org.assertj.core.api.Assertions.assertThat(fileName)
                .isEqualTo("sampleFile.jpeg");

        Path downloadDirectory = Paths.get("target", "downloads");

        Files.createDirectories(downloadDirectory);

        Path savedPath = downloadDirectory.resolve(fileName);

        download.saveAs(savedPath);

        org.assertj.core.api.Assertions.assertThat(Files.exists(savedPath))
                .isTrue();

        org.assertj.core.api.Assertions.assertThat(Files.size(savedPath))
                .isGreaterThan(0);

        page.locator(dialogPage.uploadInput).setInputFiles(savedPath);

        assertThat(page.locator(dialogPage.uploadedFilePath))
                .containsText("sampleFile.jpeg");

        return this;
    }
}