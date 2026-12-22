
package ge.tbc.testautomation.homework4.pages;

import com.microsoft.playwright.Page;

public class FormControlsPage {

    public final Page page;

    public FormControlsPage(Page page) {
        this.page = page;
    }

    public final String firstName = "#firstName";
    public final String lastName = "#lastName";
    public final String email = "#userEmail";

    public final String gender = "label[for='gender-radio-1']";

    public final String genderInput = "#gender-radio-1";

    public final String reading = "label[for='hobbies-checkbox-2']";

    public final String readingInput = "#hobbies-checkbox-2";

    public final String oldSelectMenu = "#oldSelectMenu";

    public final String autoCompleteInput = "#autoCompleteMultipleInput";

    public final String selectedColors = ".auto-complete__multi-value";

    public final String removeColor = ".auto-complete__multi-value__remove";
}
