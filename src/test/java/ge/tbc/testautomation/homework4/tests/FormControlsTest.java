package ge.tbc.testautomation.homework4.tests;

import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.homework4.steps.FormControlsSteps;
import ge.tbc.testautomation.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.Test;

@Epic("DemoQA")
@Feature("Form Controls")
public class FormControlsTest extends BaseTest {

    @Test
    @Description("Enter student details using keyboard and verify the selected values")
    @Severity(SeverityLevel.NORMAL)
    public void correctStudentDetailsWithKeyboardTest() {

        FormControlsSteps formSteps = new FormControlsSteps(page);

        formSteps.openPracticeForm(Constants.PRACTICE_FORM_URL).enterFirstName("Mia").focusLastName().enterTylorAndReplaceItWithTaylor().enterEmail("mia.taylor@example.com").selectGenderAndReading().verifyDetails();
    }

    @Test
    @Description("Select a native dropdown option and use autocomplete")
    @Severity(SeverityLevel.NORMAL)
    public void nativeSelectAndAutocompleteTest() {

        FormControlsSteps formSteps = new FormControlsSteps(page);

        formSteps.selectGreenFromSelectMenu(Constants.SELECT_MENU_URL).openAutoComplete(Constants.AUTO_COMPLETE_URL).selectBlue().selectGreenWithKeyboard().verifyBothColors().removeBlue();
    }
}