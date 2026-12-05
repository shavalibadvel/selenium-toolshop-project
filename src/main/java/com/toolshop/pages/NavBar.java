package com.toolshop.pages;

import org.openqa.selenium.WebDriver;

public class NavBar extends BasePage {
    public NavBar(WebDriver driver) {
        super(driver);
    }

    public void openHome() {
        click(byTest("nav-home"));
    }

    public void openCategory(String slug) {
        click(byTest("nav-categories"));
        click(byTest("nav-" + slug));
    }

    public void openContact() {
        click(byTest("nav-contact"));
    }

    public void openSignIn() {
        click(byTest("nav-sign-in"));
    }

    public void openCart() {
        click(byTest("nav-cart"));
    }

    public void signOut() {
        click(byTest("nav-menu"));
        click(byTest("nav-sign-out"));
    }

    public boolean isSignedOut() {
        return isShown(byTest("nav-sign-in"));
    }
}
