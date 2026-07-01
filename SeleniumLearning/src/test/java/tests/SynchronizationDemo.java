package tests;

import config.BrowserSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SynchronizationDemo {

    public static void main(String[] args)
            throws InterruptedException {

        BrowserSetup setup =
                new BrowserSetup();

        WebDriver driver =
                setup.launchBrowser();

        driver.get(
                "https://opensource-demo.orangehrmlive.com/");

        System.out.println(
                "\n===== THREAD SLEEP =====");

        Thread.sleep(3000);

        driver.findElement(
                        By.xpath("//input[@placeholder='Username']"))
                .sendKeys("Admin");

        driver.findElement(
                        By.xpath("//input[@placeholder='Password']"))
                .sendKeys("admin123");

        driver.findElement(
                        By.xpath("//button[@type='submit']"))
                .click();

        Thread.sleep(3000);

        System.out.println(
                "Dashboard Loaded Using Thread.sleep");

        driver.quit();



        driver = setup.launchBrowser();

        driver.get(
                "https://opensource-demo.orangehrmlive.com/");

        System.out.println(
                "\n===== IMPLICIT WAIT =====");

        driver.manage().timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(10));

        driver.findElement(
                        By.xpath("//input[@placeholder='Username']"))
                .sendKeys("Admin");

        driver.findElement(
                        By.xpath("//input[@placeholder='Password']"))
                .sendKeys("admin123");

        driver.findElement(
                        By.xpath("//button[@type='submit']"))
                .click();

        System.out.println(
                "Dashboard Loaded Using Implicit Wait");

        driver.quit();



        driver = setup.launchBrowser();

        driver.get(
                "https://opensource-demo.orangehrmlive.com/");

        System.out.println(
                "\n===== EXPLICIT WAIT =====");

        WebDriverWait explicitWait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10));

        explicitWait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.xpath("//input[@placeholder='Username']")));

        driver.findElement(
                        By.xpath("//input[@placeholder='Username']"))
                .sendKeys("Admin");

        driver.findElement(
                        By.xpath("//input[@placeholder='Password']"))
                .sendKeys("admin123");

        driver.findElement(
                        By.xpath("//button[@type='submit']"))
                .click();

        explicitWait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(
                                By.xpath("//h6[text()='Dashboard']")));

        System.out.println(
                "Dashboard Loaded Using Explicit Wait");

        driver.quit();



        driver = setup.launchBrowser();

        driver.get(
                "https://opensource-demo.orangehrmlive.com/");

        System.out.println(
                "\n===== FLUENT WAIT =====");

        Wait<WebDriver> fluentWait =
                new FluentWait<>(driver)
                        .withTimeout(Duration.ofSeconds(15))
                        .pollingEvery(Duration.ofSeconds(2))
                        .ignoring(org.openqa.selenium.NoSuchElementException.class);

        fluentWait.until(
                d -> d.findElement(
                        By.name("username")).isDisplayed());

        driver.findElement(By.name("username"))
                .sendKeys("Admin");

        driver.findElement(By.name("password"))
                .sendKeys("admin123");

        driver.findElement(
                        By.xpath("//button[@type='submit']"))
                .click();

        System.out.println(
                "Dashboard Loaded Using Fluent Wait");

        driver.quit();
    }
}