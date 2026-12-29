package ge.tbc.testautomation.homework5.tests;

import com.microsoft.playwright.Request;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.Tracing;
import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.homework5.steps.FruitsPageSteps;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.atomic.AtomicReference;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

public class FruitFailureTest extends BaseTest {

    @Test
    @Description("Handle HTTP 500 response")
    public void httpErrorResponseTest() {

        page.route(Constants.FRUITS_API, route ->
                route.fulfill(new Route.FulfillOptions().setStatus(500).setContentType("application/json").setBody("{\"error\":\"Service unavailable\"}")));

        Response response = page.waitForResponse(Constants.FRUITS_API, () -> page.navigate(Constants.FRUITS_URL));

        assertEquals(response.status(), 500);

        assertTrue(response.text().contains("Service unavailable"));

        new FruitsPageSteps(page).verifyFruitListEmpty();
    }

    @Test
    public void failedRequestTraceTest() {

        Request[] failedRequest = new Request[1];

        context.tracing().start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));

        try {
            page.onRequestFailed(request -> {
                if (request.url().contains("/api/v1/fruits")) {failedRequest[0] = request;}
            });

            page.route(Constants.FRUITS_API, Route::abort);

            Request request = page.waitForRequest(Constants.FRUITS_API, () -> page.navigate(Constants.FRUITS_URL)
            );


            assertNull(request.response());
            assertNotNull(request.failure());

        } finally {
            context.tracing().stop(new Tracing.StopOptions().setPath(Path.of("target/traces/failed-request.zip")));
        }
    }
};