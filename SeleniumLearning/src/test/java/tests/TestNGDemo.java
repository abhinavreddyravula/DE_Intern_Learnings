package tests;

import config.BrowserSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestNGDemo {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        BrowserSetup setup = new BrowserSetup();

        driver = setup.launchBrowser();

        driver.get("https://opensource-demo.orangehrmlive.com/");
    }

    @Test(priority = 1)
    public void loginTest() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));

        driver.findElement(By.name("username")).sendKeys("Admin");

        driver.findElement(By.name("password")).sendKeys("admin123");

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));

        System.out.println("Login Successful");
    }

    @Test(priority = 2)
    public void titleTest() {

        System.out.println("Page Title : " + driver.getTitle());
    }

    @AfterMethod
    public void closeBrowser() {

        driver.quit();
    }
}