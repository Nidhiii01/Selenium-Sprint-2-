
package com.automation.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    // Test Case 5: Verify Registration Page
    @Test(priority = 1)
    public void verifyRegistrationPage() {

        driver.findElement(By.linkText("Signup / Login")).click();

        boolean signupForm = driver.findElement(
                By.cssSelector("form[action='/signup']")).isDisplayed();

        Assert.assertTrue(signupForm,
                "Registration form is not displayed");

        System.out.println("Registration page verified");
    }

    // Test Case 6: Verify Name Field
    @Test(priority = 2)
    public void verifyNameField() {

        driver.findElement(By.linkText("Signup / Login")).click();

        boolean nameField = driver.findElement(
                By.name("name")).isDisplayed();

        Assert.assertTrue(nameField,
                "Name field is not displayed");

        System.out.println("Name field verified");
    }
}
