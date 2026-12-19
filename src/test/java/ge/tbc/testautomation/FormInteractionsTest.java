package ge.tbc.testautomation;

import com.microsoft.playwright.Locator;
import ge.tbc.testautomation.data.Constants;
import org.testng.annotations.Test;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;


public class FormInteractionsTest extends BaseTest {
    @Test
    public void hobbiesSelectionTest() {

    Locator hobbies = page.locator("div.form-check").filter(new Locator.FilterOptions().setHasText("Reading"));

    Locator clickLabel = hobbies.locator("label");

    clickLabel.click();

    assertThat(page.locator("#hobbies-checkbox-2")).isChecked();
    assertThat(page.locator("#hobbies-checkbox-1")).not().isChecked();
    }

    @Test
    public void formValuesWithAssertJ() {

        Locator firstName = page.getByPlaceholder("First Name");

        Locator lastName = page.getByPlaceholder("Last Name");

        Locator email = page.getByPlaceholder("name@example.com");

        Locator mobile = page.locator("input[placeholder='Mobile Number']");

        firstName.fill(Constants.DEMOQA_FIRST_NAME);
        lastName.fill(Constants.DEMOQA_LAST_NAME);
        email.fill(Constants.DEMOQA_EMAIL);
        mobile.fill(Constants.DEMOQA_MOBILE);

        List<String> actualValues = List.of(
                firstName.inputValue(),
                lastName.inputValue(),
                email.inputValue(),
                mobile.inputValue()
        );
        assertThat(actualValues).isNotEmpty().containsExactly(
                Constants.DEMOQA_FIRST_NAME,
                Constants.DEMOQA_LAST_NAME,
                Constants.DEMOQA_EMAIL,
                Constants.DEMOQA_MOBILE
        ).allMatch(value -> !value.isEmpty(), "All values should be non-empty");

        //AssertJ მოსახერხებელია Java კოლექციების, მათი ელემენტებისა და თანმიმდევრობის შემოწმებისთვის
        // Playwright assertThat(locator) კი უკეთესია UI მდგომარეობის შესამოწმებლად რადგან ავტომატურად ელოდება მოსალოდნელ მდგომარეობას
    }
}
