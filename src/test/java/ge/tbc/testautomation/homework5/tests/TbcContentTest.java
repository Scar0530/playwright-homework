package ge.tbc.testautomation.homework5.tests;

import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Route;
import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.homework5.steps.TbcHomePageSteps;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TbcContentTest extends BaseTest {

    @Test
    @Description("Mock public content on TBC website")
    public void tbcPublicContentMockTest() {

        page.route(Constants.TBC_CONTENT_URL, route -> {

            if (!route.request().method().equals("GET")) {route.resume();
                return;
            }

            APIResponse original = route.fetch();

            String body = original.text();

            assertTrue(body.contains(Constants.TBC_ORIGINAL_TEXT));

            String modifiedBody = body.replace(Constants.TBC_ORIGINAL_TEXT, Constants.TBC_MOCK_TEXT);

            route.fulfill(new Route.FulfillOptions().setStatus(original.status()).setContentType("application/json").setBody(modifiedBody));
        });

        Response content = page.waitForResponse(response -> response.request().method().equals("GET")
                                && response.url().equals(Constants.TBC_CONTENT_URL), () -> page.navigate(Constants.TBC_URL));

        assertEquals(content.status(), 200);

        assertTrue(content.text().contains(Constants.TBC_MOCK_TEXT));

        new TbcHomePageSteps(page).verifyText(Constants.TBC_MOCK_TEXT).verifyHeading(Constants.TBC_ORIGINAL_HEADING);
    }
}