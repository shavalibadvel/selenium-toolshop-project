package com.toolshop.tests;

import com.toolshop.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.toolshop.pages.CartPage;
import com.toolshop.pages.HomePage;
import com.toolshop.pages.NavBar;
import com.toolshop.pages.ProductPage;

public class CartCrudTest extends BaseTest {

    @Test
    public void createReadUpdateDeleteCartItem() {
        HomePage home = new HomePage(driver);
        home.search("Pliers");
        String product = home.openFirstInStockProduct();
        new ProductPage(driver).addToCart();
        new NavBar(driver).openCart();

        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.productName().contains(product), cart.productName());
        Assert.assertEquals(cart.quantity(), 1);

        cart.updateQuantity(3);
        driver.navigate().refresh();
        Assert.assertEquals(cart.quantity(), 3);

        cart.removeProduct();
        Assert.assertTrue(cart.isEmpty(), "Cart is not empty");
    }
}
