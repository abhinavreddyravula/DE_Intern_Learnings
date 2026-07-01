package tests;

import config.BrowserSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.LoginPage1;
import utilities.WaitUtils;

public class TestNGGroupingDemo {

    WebDriver driver;

    LoginPage1 loginPage;

    WaitUtils waitUtils;

    @BeforeClass
    public void setup() {

        BrowserSetup setup = new BrowserSetup();

        driver = setup.launchBrowser();

        driver.get("https://opensource-demo.orangehrmlive.com/");

        loginPage = new LoginPage1(driver);

        waitUtils = new WaitUtils(driver);

        System.out.println("Browser Opened");
    }

    @Test(groups = "Smoke", priority = 1)
    public void loginTest() {

        waitUtils.waitForElement(By.name("username"));

        loginPage.login("Admin", "admin123");

        waitUtils.waitForElement(By.xpath("//h6[text()='Dashboard']"));

        Assert.assertTrue(driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed());

        System.out.println("Login Test Passed");
    }

    @Test(groups = "Smoke", priority = 2, dependsOnMethods = "loginTest")
    public void dashboardTest() {

        String heading = driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText();

        Assert.assertEquals(heading, "Dashboard");

        System.out.println("Dashboard Test Passed");
    }

    @Test(groups = "Regression", priority = 3, dependsOnMethods = "loginTest")
    public void adminMenuTest() {

        driver.findElement(By.linkText("Admin")).click();

        waitUtils.waitForElement(By.xpath("//h6[text()='Admin']"));

        System.out.println("Admin Menu Opened");
    }

    @Test(groups = "Regression", priority = 4, dependsOnMethods = "adminMenuTest")
    public void profileTest() {

        waitUtils.waitForElement(By.className("oxd-userdropdown-name"));

        driver.findElement(By.className("oxd-userdropdown-name")).click();

        waitUtils.waitForElement(By.linkText("Logout"));

        Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());

        System.out.println("Profile Menu Verified");
    }

    @AfterClass
    public void closeBrowser() {

        driver.quit();

        System.out.println("Browser Closed");
    }
}