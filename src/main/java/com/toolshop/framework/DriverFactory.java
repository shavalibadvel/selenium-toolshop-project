package com.toolshop.framework;

import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1920,1080", "--lang=en-US");
        options.setExperimentalOption("prefs", Map.of("profile.password_manager_leak_detection", false));
        if (Config.HEADLESS) {
            options.addArguments("--headless=new");
        }
        return new ChromeDriver(options);
    }
}
