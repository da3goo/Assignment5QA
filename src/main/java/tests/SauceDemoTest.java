package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestListener;

@Listeners(TestListener.class)
public class SauceDemoTest extends BaseTest {

    @Test(priority = 1, description = "Successful Login Test")
    public void testValidLogin() {
        logger.info("Starting testValidLogin...");
        TestListener.getTest().info("Navigating to SauceDemo");

        driver.get("https://www.saucedemo.com/");
        sleep(2000);

        logger.info("Entering username and password");
        TestListener.getTest().info("Entering credentials");

        WebElement userField = driver.findElement(By.id("user-name"));
        userField.sendKeys("standard_user");
        sleep(1500);

        WebElement passField = driver.findElement(By.id("password"));
        passField.sendKeys("secret_sauce");
        sleep(1500);

        driver.findElement(By.id("login-button")).click();
        sleep(2000);

        WebElement title = driver.findElement(By.className("title"));
        logger.info("Verifying page title");

        Assert.assertTrue(title.isDisplayed());
        Assert.assertEquals(title.getText(), "Products");

        TestListener.getTest().pass("Login successful and Products page displayed");
        logger.info("testValidLogin passed.");
    }

    @Test(priority = 2, description = "Test intended to fail for Screenshot check")
    public void testFailureForScreenshot() {
        logger.info("Starting testFailureForScreenshot...");
        TestListener.getTest().info("Navigating to SauceDemo");

        driver.get("https://www.saucedemo.com/");
        sleep(2000);

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        sleep(1500);

        driver.findElement(By.id("password")).sendKeys("bleblebleeeeeeeeeee");
        sleep(1500);

        driver.findElement(By.id("login-button")).click();
        sleep(2000);

        logger.error("Attempting to find an element that won't be there because login failed");

        WebElement title = driver.findElement(By.className("title"));

        Assert.assertEquals(title.getText(), "Products");
    }
}