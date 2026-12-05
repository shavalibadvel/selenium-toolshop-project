package com.toolshop.pages;

import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void addToCart() {
        click(byTest("add-to-cart"));
        waitForToast("Product added to shopping cart");
    }
}
