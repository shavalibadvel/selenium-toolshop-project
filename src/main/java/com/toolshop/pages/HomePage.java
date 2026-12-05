package com.toolshop.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {
    private static final By PRODUCT_NAMES = By.cssSelector("a[data-test^='product-'] [data-test='product-name']");
    private static final By IN_STOCK_CARDS = By.xpath(
            "//a[starts-with(@data-test,'product-')][not(.//*[@data-test='out-of-stock'])]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isShown(PRODUCT_NAMES);
    }

    public void search(String term) {
        visible(PRODUCT_NAMES);
        type(byTest("search-query"), term);
        click(byTest("search-submit"));
        visible(byTest("search_completed"));
    }

    public List<String> productNames() {
        return wait.until(d -> d.findElements(PRODUCT_NAMES).stream()
                .map(element -> element.getText().trim())
                .toList());
    }

    public String openFirstInStockProduct() {
        return wait.until(d -> {
            WebElement name = d.findElement(IN_STOCK_CARDS).findElement(byTest("product-name"));
            String value = name.getText().trim();
            if (value.isEmpty()) {
                return null;
            }
            scrollAndClick(name);
            return value;
        });
    }
}
