package tests;

import config.BrowserSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LocatorsDemo {

    public static void main(String[] args) throws InterruptedException {

        BrowserSetup setup = new BrowserSetup();

        WebDriver driver = setup.launchBrowser();

        driver.get(
                "file:///C:/Users/Abhinav/Desktop/SeleniumLearning/QuizApp/HomePage.html");

        driver.findElement(By.id("name"))
                .sendKeys("ID Locator");

        Thread.sleep(2000);
        driver.navigate().refresh();

        driver.findElement(By.name("fullName"))
                .sendKeys("Name Locator");

        Thread.sleep(2000);
        driver.navigate().refresh();

        driver.findElement(By.cssSelector("#name"))
                .sendKeys("CSS Selector Locator");

        Thread.sleep(2000);
        driver.navigate().refresh();

        driver.findElement(
                        By.xpath("//input[@id='name']"))
                .sendKeys("XPath Locator");

        Thread.sleep(2000);
        driver.navigate().refresh();

        driver.findElement(By.className("input-field"))
                .sendKeys("Class Name Locator");

        Thread.sleep(2000);
        driver.navigate().refresh();

        driver.findElement(By.linkText("Need Help?"))
                .click();

        Thread.sleep(2000);

        driver.findElement(By.partialLinkText("Help"))
                .click();

        Thread.sleep(2000);
        
        driver.findElement(By.tagName("input"))
                .sendKeys("Tag Name Locator");

        Thread.sleep(5000);

        driver.quit();
    }
}