package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage1 {

    WebDriver driver;

    By username =
            By.name("username");

    By password =
            By.name("password");

    By loginButton =
            By.xpath("//button[@type='submit']");

    public LoginPage1 (WebDriver driver) {

        this.driver = driver;
    }

    public void login(
            String user,
            String pass) {

        driver.findElement(username)
                .sendKeys(user);

        driver.findElement(password)
                .sendKeys(pass);

        driver.findElement(loginButton)
                .click();
    }
}