
package ge.tbc.testautomation.homework4.steps;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.homework4.pages.FormControlsPage;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FormControlsSteps {
    private final Page page;
    private final FormControlsPage form;

    public FormControlsSteps(Page page) {
        this.page = page;
        this.form = new FormControlsPage(page);
    }

    @Step("Open practice form")
    public FormControlsSteps openPracticeForm(String url) {
        page.navigate(url);
        return this;
    }

    @Step("Enter first name: {firstName}")
    public FormControlsSteps enterFirstName(String firstName) {
        page.locator(form.firstName).fill(firstName);
        return this;
    }

    @Step("focus lastName using Tab")
    public FormControlsSteps focusLastName() {
        page.locator(form.firstName).press("Tab");

        assertThat(page.locator(form.lastName)).isFocused();
        return this;
    }

    @Step("Enter Tylor and replace it with Taylor using keyboard")
    public FormControlsSteps enterTylorAndReplaceItWithTaylor() {
        Locator lastName = page.locator(form.lastName);

        lastName.fill("Tylor");
        lastName.press("ControlOrMeta+a");
        lastName.pressSequentially("Taylor");

        assertThat(lastName).hasValue("Taylor");

        return this;
    }

    @Step("Enter email {email}")
    public FormControlsSteps enterEmail(String email) {
        page.locator(form.email).fill(email);
        return this;
    }

    @Step("Select Male gender and Reading hobby")
    public FormControlsSteps selectGenderAndReading() {
        page.locator(form.gender).click();
        page.locator(form.reading).click();

        assertThat(page.locator(form.genderInput)).isChecked();
        assertThat(page.locator(form.readingInput)).isChecked();

        return this;
    }

    @Step("Verify student details")
    public FormControlsSteps verifyDetails() {
        assertThat(page.locator(form.lastName)).hasValue("Taylor");
        assertThat(page.locator(form.email)).hasValue("mia.taylor@example.com");

        assertThat(page.locator(form.genderInput)).isChecked();
        assertThat(page.locator(form.readingInput)).isChecked();

        return this;
    }

    @Step("Open Select Menu and select Green")
    public FormControlsSteps selectGreenFromSelectMenu(String url) {
        page.navigate(url);

        Locator select = page.locator(form.oldSelectMenu);

        select.selectOption("2");

        assertThat(select.locator("option:checked"))
                .hasText("Green");

        return this;
    }

    @Step("Open Auto Complete page")
    public FormControlsSteps openAutoComplete(String url) {
        page.navigate(url);
        return this;
    }

    @Step("Enter Blu and select Blue suggestion")
    public FormControlsSteps selectBlue() {
        Locator input = page.locator(form.autoCompleteInput);
        Locator colors = page.locator("#autoCompleteMultiple");

        input.fill("Blu");

        page.getByRole(AriaRole.OPTION,
                new Page.GetByRoleOptions().setName("Blue")).click();

        assertThat(colors.getByText("Blue",
                new Locator.GetByTextOptions().setExact(true))).isVisible();

        return this;
    }

    @Step("Enter Gre and select Green using Enter")
    public FormControlsSteps selectGreenWithKeyboard() {
        Locator input = page.locator(form.autoCompleteInput);
        Locator colors = page.locator("#autoCompleteMultiple");

        input.fill("Gre");

        assertThat(page.getByRole(AriaRole.OPTION,
                new Page.GetByRoleOptions().setName("Green"))).isVisible();

        input.press("Enter");

        assertThat(colors.getByText("Green",
                new Locator.GetByTextOptions().setExact(true))).isVisible();

        return this;
    }

    @Step("Verify Blue and Green chips are selected")
    public FormControlsSteps verifyBothColors() {
        Locator colors = page.locator("#autoCompleteMultiple");

        assertThat(colors.getByText("Blue",
                new Locator.GetByTextOptions().setExact(true))).isVisible();

        assertThat(colors.getByText("Green",
                new Locator.GetByTextOptions().setExact(true))).isVisible();

        return this;
    }

    @Step("Remove Blue color chip")
    public FormControlsSteps removeBlue() {
        Locator selectedColors = page.locator(form.selectedColors);

        Locator blueChip = selectedColors.filter(
                new Locator.FilterOptions().setHasText("Blue"));

        blueChip.locator(form.removeColor).click();

        assertThat(selectedColors).hasCount(1);
        assertThat(selectedColors).hasText("Green");

        return this;
    }
}
