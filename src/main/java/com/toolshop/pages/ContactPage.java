package com.toolshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ContactPage extends BasePage {
    public ContactPage(WebDriver driver) {
        super(driver);
    }

    public void fill(String firstName, String lastName, String email, String subject, String message) {
        type(byTest("first-name"), firstName);
        type(byTest("last-name"), lastName);
        type(byTest("email"), email);
        new Select(visible(byTest("subject"))).selectByValue(subject);
        type(byTest("message"), message);
    }

    public void submit() {
        click(byTest("contact-submit"));
    }

    public boolean isSent() {
        return hasText(By.cssSelector("div[role='alert']"), "Thanks for your message");
    }

    public boolean showsRequiredErrors() {
        return isShown(byTest("subject-error")) && isShown(byTest("message-error"));
    }
}
