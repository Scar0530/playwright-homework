package ge.tbc.testautomation;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import ge.tbc.testautomation.data.Constants;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LocatorStrategiesTest extends BaseTest {

    @Test
    public void locatorStrategiesTest() {

        Locator firstNameLocator = page.getByPlaceholder("First Name");

        Locator lastNameLocator = page.getByPlaceholder("Last Name");

        Locator emailLocator = page.getByPlaceholder("name@example.com");

        firstNameLocator.fill(Constants.DEMOQA_FIRST_NAME);
        lastNameLocator.fill(Constants.DEMOQA_LAST_NAME);
        emailLocator.fill(Constants.DEMOQA_EMAIL);

        assertThat(firstNameLocator).hasValue(Constants.DEMOQA_FIRST_NAME);
        assertThat(lastNameLocator).hasValue(Constants.DEMOQA_LAST_NAME);
        assertThat(emailLocator).hasValue(Constants.DEMOQA_EMAIL);

        // უპირატესობას ვანიჭებ მარტივ და გასაგებ ლოკატორებს
        // ასევე ესენი ნაკლებად არიან დამოკიდებუნლნი საიტის DOM სტრუქტურაზე
        // რაც ნიშნავს რომ თუ საიტის სტრუქტურა შეიცვლება მათი მუშაობის ალბათობა მაღალია
    }

    @Test
    public void cssVsXpathTest(){

        Locator mobileCSS = page.locator("input[placeholder='Mobile Number']");
        Locator mobileXpath = page.locator("//input[@placeholder='Mobile Number']");

        assertThat(mobileCSS).isVisible();
        assertThat(mobileXpath).isVisible();

        mobileCSS.fill(Constants.DEMOQA_MOBILE);

        assertThat(mobileXpath).hasValue(Constants.DEMOQA_MOBILE);

        // CSS იყენებს CSS სელექტორების სინტაქსს
        // ხოლო Xpath იყენებს HTML დოკუმენტის ელემენტების გზით მოძებნას
    }
}