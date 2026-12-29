package ge.tbc.testautomation.homework5.tests;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Route;
import ge.tbc.testautomation.BaseTest;
import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.homework5.steps.FruitsPageSteps;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class FruitMockingTest extends BaseTest {

    @Test
    @Description("Mock API response with Mango and Kiwi")
    public void mockFruitListTest() {

        page.route(Constants.FRUITS_API, route -> {

            JsonArray fruits = new JsonArray();

            JsonObject mango = new JsonObject();
            mango.addProperty("id", 1);
            mango.addProperty("name", "Mango");

            JsonObject kiwi = new JsonObject();
            kiwi.addProperty("id", 2);
            kiwi.addProperty("name", "Kiwi");

            fruits.add(mango);
            fruits.add(kiwi);

            route.fulfill(new Route.FulfillOptions().setStatus(200).setContentType("application/json").setBody(fruits.toString()));
        });

        new FruitsPageSteps(page).openPage(Constants.FRUITS_URL).verifyMangoAndKiwi();
    }

    @Test
    @Description("Modify one fruit in the real API response")
    public void modifyFruitResponseTest() {

        String[] originalFruit = new String[1];

        page.route(Constants.FRUITS_API, route -> {

            APIResponse response = route.fetch();

            JsonArray fruits = JsonParser.parseString(response.text()).getAsJsonArray();

            JsonObject fruitToModify = fruits.get(0).getAsJsonObject();
            JsonObject unchangedFruit = fruits.get(1).getAsJsonObject();

            originalFruit[0] = (unchangedFruit.get("name").getAsString());

            fruitToModify.addProperty("name", "Classroom Fruit");

            route.fulfill(new Route.FulfillOptions().setStatus(response.status()).setContentType("application/json").setBody(fruits.toString()));
        });

        page.waitForResponse(Constants.FRUITS_API, () -> page.navigate(Constants.FRUITS_URL));

        new FruitsPageSteps(page).verifyModifiedFruit(originalFruit[0]);
    }
}