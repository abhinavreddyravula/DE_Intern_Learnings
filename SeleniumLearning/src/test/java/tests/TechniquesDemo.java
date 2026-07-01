package tests;

import config.BrowserSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TechniquesDemo {

    public static void main(String[] args) throws InterruptedException {

        BrowserSetup setup = new BrowserSetup();

        WebDriver driver = setup.launchBrowser();

        driver.get("https://opensource-demo.orangehrmlive.com/");

        Thread.sleep(5000);

        driver.findElement(
                        By.xpath("//input[@placeholder='Username']"))
                .sendKeys("Admin");

        driver.findElement(
                        By.xpath("//input[@placeholder='Password']"))
                .sendKeys("admin123");

        System.out.println(
                "Username Displayed : " +
                        driver.findElement(
                                        By.xpath("//input[@placeholder='Username']"))
                                .isDisplayed());

        System.out.println(
                "Username Enabled : " +
                        driver.findElement(
                                        By.xpath("//input[@placeholder='Username']"))
                                .isEnabled());

        System.out.println(
                "Username Placeholder : " +
                        driver.findElement(
                                        By.xpath("//input[@placeholder='Username']"))
                                .getAttribute("placeholder"));

        System.out.println(
                "Login Button Text : " +
                        driver.findElement(
                                        By.xpath("//button[@type='submit']"))
                                .getText());

        driver.findElement(
                        By.xpath("//button[@type='submit']"))
                .click();

        Thread.sleep(5000);

        System.out.println(
                "Current URL : " +
                        driver.getCurrentUrl());

        String dashboardTitle =
                driver.findElement(
                                By.xpath("//h6[text()='Dashboard']"))
                        .getText();

        System.out.println(
                "Dashboard Title : " +
                        dashboardTitle);

        driver.quit();
    }
}