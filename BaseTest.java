
package com.automation.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;

public class BaseTest {

   public static  WebDriver driver;

    @BeforeSuite
    public void openBrowser() {

    	System.setProperty("webdriver.chrome.driver",
    	        "C:\\Web\\chromedriver-win64\\chromedriver.exe");

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://automationexercise.com/");

        System.out.println("Website opened successfully");
        System.out.println("Page Title: " + driver.getTitle());
    }

    @AfterSuite
    public void closeBrowser() {

        if (driver != null) {
            driver.quit();
        }

        System.out.println("Browser closed successfully");
    }
}
