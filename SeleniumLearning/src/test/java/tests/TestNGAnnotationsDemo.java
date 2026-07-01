package tests;

import config.BrowserSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestNGAnnotationsDemo {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {

        BrowserSetup setup = new BrowserSetup();

        driver = setup.launchBrowser();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/");

        System.out.println("Browser Opened");
    }

    @Test(priority = 1)
    public void loginTest() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

        driver.findElement(By.name("username")).sendKeys("Admin");

        driver.findElement(By.name("password")).sendKeys("admin123");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));

        Assert.assertTrue(driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed());

        System.out.println("Login Test Passed");
    }

    @Test(priority = 2, dependsOnMethods = "loginTest")
    public void dashboardTest() {

        String heading = driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText();

        Assert.assertEquals(heading, "Dashboard");

        System.out.println("Dashboard Test Passed");
    }

    @AfterClass
    public void closeBrowser() {

        driver.quit();

        System.out.println("Browser Closed");
    }
}