package com.toolshop.tests;

import com.toolshop.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.toolshop.pages.ContactPage;
import com.toolshop.pages.NavBar;

public class ContactFormTest extends BaseTest {

    @Test
    public void validFormIsSent() {
        new NavBar(driver).openContact();
        ContactPage contact = new ContactPage(driver);
        contact.fill("Test", "User", "test.user@example.com", "warranty",
                "This is an automated test message that is longer than fifty characters.");
        contact.submit();
        Assert.assertTrue(contact.isSent(), "Confirmation message is missing");
    }

    @Test
    public void emptyFormShowsValidationErrors() {
        new NavBar(driver).openContact();
        ContactPage contact = new ContactPage(driver);
        contact.submit();
        Assert.assertTrue(contact.showsRequiredErrors(), "Required field errors are missing");
    }
}
