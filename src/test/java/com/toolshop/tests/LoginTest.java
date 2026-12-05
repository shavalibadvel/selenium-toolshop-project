package com.toolshop.tests;

import com.toolshop.base.BaseTest;
import com.toolshop.framework.Config;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.toolshop.pages.LoginPage;
import com.toolshop.pages.NavBar;

public class LoginTest extends BaseTest {

    @Test
    public void validUserCanLogInAndOut() {
        NavBar nav = new NavBar(driver);
        nav.openSignIn();
        new LoginPage(driver).login(Config.EMAIL, Config.PASSWORD);
        Assert.assertTrue(nav.hasTitle("My account"), "Account page did not open");

        nav.signOut();
        Assert.assertTrue(nav.isSignedOut(), "Sign in link did not come back");
    }

    @Test
    public void wrongCredentialsShowAnError() {
        new NavBar(driver).openSignIn();
        LoginPage login = new LoginPage(driver);
        login.login("nobody@example.com", "wrong-password");
        Assert.assertTrue(login.errorMessage().contains("Invalid email or password"), login.errorMessage());
    }

    @Test
    public void emptyLoginShowsValidationErrors() {
        new NavBar(driver).openSignIn();
        LoginPage login = new LoginPage(driver);
        Assert.assertTrue(login.isFormReady(), "Login fields are not enabled");

        login.submit();
        Assert.assertTrue(login.showsRequiredErrors(), "Required field errors are missing");
    }
}
