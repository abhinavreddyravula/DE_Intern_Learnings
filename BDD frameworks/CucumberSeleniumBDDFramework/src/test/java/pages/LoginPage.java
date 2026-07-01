package pages;

import hooks.Hooks;
import org.openqa.selenium.By;

public class LoginPage {

    By username = By.name("username");

    By password = By.name("password");

    By loginButton = By.xpath("//button[@type='submit']");

    By pimMenu = By.xpath("//span[text()='PIM']");

    By employeeSearchBox =
            By.xpath("//input[@placeholder='Type for hints...']");

    public void login(String user, String pass) {

        Hooks.driver.findElement(username).sendKeys(user);

        Hooks.driver.findElement(password).sendKeys(pass);

        Hooks.driver.findElement(loginButton).click();
    }

    public void clickPIM() {

        Hooks.driver.findElement(pimMenu).click();
    }

    public void searchEmployee(String employeeName) {

        Hooks.driver.findElement(employeeSearchBox)
                .sendKeys(employeeName);
    }
}