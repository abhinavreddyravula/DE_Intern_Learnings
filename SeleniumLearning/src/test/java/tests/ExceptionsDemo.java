package tests;

import config.BrowserSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExceptionsDemo {

    public static void main(String[] args) throws InterruptedException {

        BrowserSetup setup =
                new BrowserSetup();

        WebDriver driver =
                setup.launchBrowser();

        System.out.println("\n===== NoSuchElementException =====");

        try {

            driver.get(
                    "https://opensource-demo.orangehrmlive.com/");

            driver.findElement(
                    By.id("wrongId"));

        } catch (Exception e) {

            System.out.println(
                    e.getClass().getSimpleName());
        }

        System.out.println("\n===== StaleElementReferenceException =====");

        try {

            driver.get(
                    "https://opensource-demo.orangehrmlive.com/");

            WebElement username =
                    driver.findElement(
                            By.name("username"));

            driver.navigate().refresh();

            username.sendKeys("Admin");

        } catch (Exception e) {

            System.out.println(
                    e.getClass().getSimpleName());
        }

        System.out.println("\n===== ElementNotInteractableException =====");

        try {

            driver.get(
                    "https://the-internet.herokuapp.com/dynamic_loading/1");

            driver.findElement(
                            By.id("finish"))
                    .sendKeys("Hello");

        } catch (Exception e) {

            System.out.println(
                    e.getClass().getSimpleName());
        }

        System.out.println("\n===== TimeoutException =====");

        try {

            WebDriverWait wait =
                    new WebDriverWait(
                            driver,
                            Duration.ofSeconds(2));

            wait.until(
                    ExpectedConditions
                            .visibilityOfElementLocated(
                                    By.id("wrongId")));

        } catch (TimeoutException e) {

            System.out.println(
                    e.getClass().getSimpleName());
        }

        System.out.println("\n===== NoAlertPresentException =====");

        try {

            driver.get(
                    "https://opensource-demo.orangehrmlive.com/");

            driver.switchTo()
                    .alert();

        } catch (Exception e) {

            System.out.println(
                    e.getClass().getSimpleName());
        }

        System.out.println("\n===== InvalidSelectorException =====");

        try {

            driver.findElement(
                    By.xpath("//input[@id='user'"));

        } catch (Exception e) {

            System.out.println(
                    e.getClass().getSimpleName());
        }

        driver.quit();
    }
}