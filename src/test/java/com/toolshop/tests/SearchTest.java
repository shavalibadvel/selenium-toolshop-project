package com.toolshop.tests;

import com.toolshop.base.BaseTest;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.toolshop.pages.HomePage;

public class SearchTest extends BaseTest {

    @Test
    public void searchShowsOnlyMatchingProducts() {
        HomePage home = new HomePage(driver);
        home.search("Pliers");

        List<String> names = home.productNames();
        Assert.assertFalse(names.isEmpty(), "No search results");
        for (String name : names) {
            Assert.assertTrue(name.toLowerCase().contains("pliers"), "Unexpected result: " + name);
        }
    }
}
