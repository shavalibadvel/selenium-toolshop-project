package com.toolshop.base;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = ((BaseTest) result.getInstance()).getDriver();
        if (driver == null) {
            return;
        }
        String name = result.getName() + "_" + System.currentTimeMillis() + ".png";
        try {
            Path folder = Files.createDirectories(Path.of("target", "screenshots"));
            Files.write(folder.resolve(name), ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
            Reporter.setCurrentTestResult(result);
            Reporter.log("<a href='../screenshots/" + name + "'>Screenshot: " + name + "</a>");
        } catch (IOException | WebDriverException e) {
            System.err.println("Could not save screenshot: " + e.getMessage());
        }
    }
}
