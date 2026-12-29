package ge.tbc.testautomation.testng2.factory;

import com.microsoft.playwright.Browser;

public class DeviceFactory {
    public static Browser.NewContextOptions create(String profile, String browserName) {
        return switch (profile) {
            case "desktop" -> new Browser.NewContextOptions().setViewportSize(1440, 900);
            case "tablet" -> touchDevice(768, 1024, browserName).setDeviceScaleFactor(2);
            case "mobile" -> touchDevice(391, 844, browserName).setDeviceScaleFactor(3);
            default -> throw new IllegalArgumentException("Unknown profile: " + profile);
        };
    }

    private static Browser.NewContextOptions touchDevice(int width, int height, String browserName) {
        Browser.NewContextOptions options = new Browser.NewContextOptions().setViewportSize(width, height).setHasTouch(true);
        if (!browserName.equals("firefox")) {
            options.setIsMobile(true);
        }
        return options;
    }
}