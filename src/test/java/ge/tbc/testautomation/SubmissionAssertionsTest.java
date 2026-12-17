package ge.tbc.testautomation;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.data.Constants;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SubmissionAssertionsTest extends BaseTest {
    @Test
    public void submitFormTest() {
        page.getByPlaceholder("First Name").fill(Constants.DEMOQA_FIRST_NAME);
        page.getByPlaceholder("Last Name").fill(Constants.DEMOQA_LAST_NAME);
        page.getByPlaceholder("name@example.com").fill(Constants.DEMOQA_EMAIL);
        page.locator("label[for='gender-radio-1']").click();
        page.locator("input[placeholder='Mobile Number']").fill(Constants.DEMOQA_MOBILE);
        page.locator("label[for='hobbies-checkbox-2']").click();
        page.getByPlaceholder("Current Address").fill(Constants.DEMOQA_ADDRESS);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();

        Locator confirmationModal = page.locator("div.modal-content");

        assertThat(confirmationModal).isVisible();

        assertThat(confirmationModal).containsText(Constants.DEMOQA_FIRST_NAME);
        assertThat(confirmationModal).containsText(Constants.DEMOQA_EMAIL);
        assertThat(confirmationModal).containsText(Constants.DEMOQA_MOBILE);
        assertThat(confirmationModal).containsText(Constants.DEMOQA_HOBBY);

        // Playwright ავტომატურად ელოდება ელემენტის გამოჩენას ამიტომ Threat.Sleep() არ არის საჭირო
    }
}
