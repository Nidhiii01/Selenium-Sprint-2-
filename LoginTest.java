
package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // Test Case 3: Verify Login Page
    @Test(priority = 1)
    public void verifyLoginPage() {

        driver.findElement(By.linkText("Signup / Login")).click();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        boolean loginHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(text(),'Login to your account')]")
                )).isDisplayed();

        Assert.assertTrue(loginHeading,
                "Login heading is not displayed");

        System.out.println("Login page verified");
    }

    // Test Case 4: Verify Invalid Login
    @Test(priority = 2)
    public void verifyInvalidLogin() {

        driver.findElement(By.linkText("Signup / Login")).click();

        driver.findElement(By.cssSelector(
                "input[data-qa='login-email']"))
                .sendKeys("wronguser123@gmail.com");

        driver.findElement(By.cssSelector(
                "input[data-qa='login-password']"))
                .sendKeys("wrongpassword123");

        driver.findElement(By.cssSelector(
                "button[data-qa='login-button']")).click();

        boolean errorMessage = driver.getPageSource()
                .contains("Your email or password is incorrect!");

        Assert.assertTrue(errorMessage,
                "Error message is not displayed");

        System.out.println("Invalid login verified");
    }
}
