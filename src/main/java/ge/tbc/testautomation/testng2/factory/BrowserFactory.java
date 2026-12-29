package ge.tbc.testautomation.testng2.factory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public class BrowserFactory {
    public static Browser create(Playwright playwright, String name) {
        BrowserType type = switch (name) {
            case "chromium" -> playwright.chromium();
            case "firefox" -> playwright.firefox();
            case "webkit" -> playwright.webkit();
            default -> throw new IllegalArgumentException("Unknown browser: " + name);
        };
        return type.launch(new BrowserType.LaunchOptions().setHeadless(false));
    }
}