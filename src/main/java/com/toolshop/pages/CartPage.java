package com.toolshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    private static final By TITLE = byTest("product-title");
    private static final By QUANTITY = byTest("product-quantity");
    private static final By REMOVE = By.cssSelector("app-cart tbody tr a.btn-danger");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String productName() {
        return text(TITLE);
    }

    public int quantity() {
        return wait.until(d -> {
            String value = d.findElement(QUANTITY).getDomProperty("value");
            return value == null || value.isEmpty() ? null : Integer.valueOf(value);
        });
    }

    public void updateQuantity(int quantity) {
        quantity();
        visible(QUANTITY).sendKeys(Keys.END, Keys.BACK_SPACE, Keys.BACK_SPACE, String.valueOf(quantity), Keys.TAB);
        waitForToast("Product quantity updated");
    }

    public void removeProduct() {
        click(REMOVE);
        wait.until(ExpectedConditions.numberOfElementsToBe(TITLE, 0));
    }

    public boolean isEmpty() {
        return hasText(By.cssSelector("app-cart"), "The cart is empty");
    }
}
