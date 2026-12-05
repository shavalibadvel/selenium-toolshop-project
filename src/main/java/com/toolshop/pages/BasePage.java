package com.toolshop.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.ignoring(StaleElementReferenceException.class, ElementClickInterceptedException.class);
    }

    protected static By byTest(String name) {
        return By.cssSelector("[data-test='" + name + "']");
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(d -> {
            WebElement element = d.findElement(locator);
            if (!element.isDisplayed() || !element.isEnabled()) {
                return false;
            }
            scrollAndClick(element);
            return true;
        });
    }

    protected void scrollAndClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", element);
        element.click();
    }

    protected void type(By locator, String value) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(value);
    }
    protected String text(By locator) {
        return wait.until(d -> {
            String value = d.findElement(locator).getText().trim();
            return value.isEmpty() ? null : value;
        });
    }

    protected boolean isShown(By locator) {
        try {
            return visible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean hasText(By locator, String expected) {
        try {
            return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, expected));
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void waitForToast(String message) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("toast-container"), message));
    }

    public boolean hasTitle(String title) {
        return hasText(byTest("page-title"), title);
    }

    public boolean urlContains(String part) {
        try {
            return wait.until(ExpectedConditions.urlContains(part));
        } catch (TimeoutException e) {
            return false;
        }
    }
}
