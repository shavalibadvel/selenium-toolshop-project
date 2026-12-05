package com.toolshop.tests;

import com.toolshop.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.toolshop.pages.HomePage;
import com.toolshop.pages.NavBar;

public class NavigationTest extends BaseTest {

    @DataProvider
    public Object[][] categories() {
        return new Object[][]{
                {"hand-tools", "Hand Tools"},
                {"power-tools", "Power Tools"},
                {"other", "Other"}
        };
    }

    @Test(dataProvider = "categories")
    public void categoryMenuOpensTheCategory(String slug, String name) {
        NavBar nav = new NavBar(driver);
        nav.openCategory(slug);
        Assert.assertTrue(nav.urlContains("/category/" + slug), driver.getCurrentUrl());
        Assert.assertTrue(nav.hasTitle("Category: " + name), "Wrong page title");
    }

    @Test
    public void menuMovesBetweenContactAndHome() {
        NavBar nav = new NavBar(driver);
        nav.openContact();
        Assert.assertTrue(nav.urlContains("/contact"), driver.getCurrentUrl());

        nav.openHome();
        Assert.assertTrue(new HomePage(driver).isLoaded(), "Home page products did not load");
    }
}
