package tests;

import config.BrowserSetup;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PopupDemo {

    public static void main(String[] args)
            throws InterruptedException {

        BrowserSetup setup =
                new BrowserSetup();

        WebDriver driver =
                setup.launchBrowser();

        driver.get(
                "https://the-internet.herokuapp.com/javascript_alerts");

        Thread.sleep(3000);

        System.out.println(
                "\n===== SIMPLE ALERT =====");

        driver.findElement(
                        By.xpath("//button[text()='Click for JS Alert']"))
                .click();

        Alert simpleAlert =
                driver.switchTo().alert();

        System.out.println(
                "Alert Text : "
                        + simpleAlert.getText());

        simpleAlert.accept();

        System.out.println(
                driver.findElement(By.id("result"))
                        .getText());

        Thread.sleep(2000);

        System.out.println(
                "\n===== CONFIRM ALERT =====");

        driver.findElement(
                        By.xpath("//button[text()='Click for JS Confirm']"))
                .click();

        Alert confirmAlert =
                driver.switchTo().alert();

        System.out.println(
                "Alert Text : "
                        + confirmAlert.getText());

        confirmAlert.dismiss();

        System.out.println(
                driver.findElement(By.id("result"))
                        .getText());

        Thread.sleep(2000);

        System.out.println(
                "\n===== PROMPT ALERT =====");

        driver.findElement(
                        By.xpath("//button[text()='Click for JS Prompt']"))
                .click();

        Alert promptAlert =
                driver.switchTo().alert();

        System.out.println(
                "Alert Text : "
                        + promptAlert.getText());

        promptAlert.sendKeys("Abhinav");

        promptAlert.accept();

        System.out.println(
                driver.findElement(By.id("result"))
                        .getText());

        Thread.sleep(2000);

        driver.quit();
    }
}