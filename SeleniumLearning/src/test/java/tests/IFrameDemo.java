package tests;

import config.BrowserSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class IFrameDemo {

    public static void main(String[] args) {

        BrowserSetup setup =
                new BrowserSetup();

        WebDriver driver =
                setup.launchBrowser();

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(10));

        driver.get(
                "https://the-internet.herokuapp.com/iframe");

        WebElement frame =
                wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(
                                        By.id("mce_0_ifr")));

        driver.switchTo().frame(frame);

        WebElement textBox =
                wait.until(
                        ExpectedConditions
                                .visibilityOfElementLocated(
                                        By.id("tinymce")));

        textBox.sendKeys(
                Keys.chord(Keys.CONTROL, "a"));

        textBox.sendKeys(
                "Learning IFrames in Selenium");

        driver.switchTo().defaultContent();

        String heading =
                wait.until(
                                ExpectedConditions
                                        .visibilityOfElementLocated(
                                                By.tagName("h3")))
                        .getText();

        System.out.println(
                "Page Heading : "
                        + heading);

        driver.quit();
    }
}