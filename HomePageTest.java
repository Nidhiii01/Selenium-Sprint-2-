package com.automation.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyHomePage() {

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("Automation Exercise"),
                "Home page title is incorrect");

        System.out.println("Home page verified");
    }

    @Test(priority = 2)
    public void verifySignupLink() {

        boolean signup = driver.findElement(
                By.linkText("Signup / Login")).isDisplayed();

        Assert.assertTrue(signup, "Signup link is not displayed");

        System.out.println("Signup link verified");
    }
}
