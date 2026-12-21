
package com.automation.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    // Test Case 7: Verify Products Page
    @Test(priority = 1)
    public void verifyProductsPage() {

        driver.findElement(By.linkText("products")).click();

        boolean products = driver.getPageSource()
                .contains("ALL PRODUCTS");

        Assert.assertTrue(products,
                "Products page is not displayed");

        System.out.println("Products page verified");
    }

    // Test Case 8: Verify Search Product
    @Test(priority = 2)
    public void verifySearchProduct() {

        driver.findElement(By.linkText("products")).click();

        driver.findElement(By.id("search_product"))
                .sendKeys("Blue Top");

        driver.findElement(By.id("submit_search")).click();

        boolean result = driver.getPageSource()
                .contains("SEARCHED PRODUCTS");

        Assert.assertTrue(result,
                "Search result is not displayed");

        System.out.println("Product search verified");
    }
}

