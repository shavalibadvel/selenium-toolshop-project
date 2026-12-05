package com.toolshop.pages;

import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        type(byTest("email"), email);
        type(byTest("password"), password);
        submit();
    }

    public void submit() {
        click(byTest("login-submit"));
    }

    public boolean isFormReady() {
        return visible(byTest("email")).isEnabled()
                && visible(byTest("password")).isEnabled()
                && visible(byTest("login-submit")).isEnabled();
    }

    public boolean showsRequiredErrors() {
        return isShown(byTest("email-error")) && isShown(byTest("password-error"));
    }

    public String errorMessage() {
        return text(byTest("login-error"));
    }
}
