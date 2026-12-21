package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    // Test Case 9: Verify Cart Page
    @Test(priority = 1)
    public void verifyCartPage() {

        driver.findElement(By.linkText("Cart")).click();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        WebElement cartHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Shopping Cart')]")
                ));

        Assert.assertTrue(cartHeading.isDisplayed(),
                "Cart page is not displayed");

        System.out.println("Cart page verified");
    }

    // Test Case 10: Verify Add to Cart
    @Test(priority = 2)
    public void verifyAddToCart() {

        driver.findElement(By.linkText("Products")).click();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        WebElement addButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//a[contains(@class,'add-to-cart')])[1]")
                ));

        addButton.click();

        WebElement addedMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Added!')]")
                ));

        Assert.assertTrue(addedMessage.isDisplayed(),
                "Product was not added to cart");

        System.out.println("Add to cart verified");
    }
}
