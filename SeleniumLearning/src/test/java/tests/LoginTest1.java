package tests;

import config.BrowserSetup;
import pages.LoginPage1 ;
import utilities.WaitUtils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest1 {

    WebDriver driver;

    LoginPage1  loginPage;

    WaitUtils waitUtils;

    @BeforeClass
    public void setup() {

        BrowserSetup setup =
                new BrowserSetup();

        driver =
                setup.launchBrowser();

        driver.get(
                "https://opensource-demo.orangehrmlive.com/");

        loginPage =
                new LoginPage1 (driver);

        waitUtils =
                new WaitUtils(driver);
    }

    @Test
    public void loginTest() {

        waitUtils.waitForElement(
                By.name("username"));

        loginPage.login(
                "Admin",
                "admin123");

        waitUtils.waitForElement(
                By.xpath("//h6[text()='Dashboard']"));

        Assert.assertTrue(
                driver.findElement(
                                By.xpath("//h6[text()='Dashboard']"))
                        .isDisplayed());

        System.out.println(
                "Login Successful");
    }

    @AfterClass
    public void closeBrowser() {

        driver.quit();
    }
}