package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResultPage extends BasePage {

    public ResultPage(WebDriver driver) {
        super(driver);
    }

    By userName = By.id("userName");

    By scoreText = By.id("scoreText");

    By resultStatus = By.id("resultStatus");

    By restartBtn = By.id("restartBtn");

    By homeLink = By.id("homeLink");

    public String getUserName() {

        return driver.findElement(userName)
                .getText();
    }

    public String getScore() {

        return driver.findElement(scoreText)
                .getText();
    }

    public String getResultStatus() {

        return driver.findElement(resultStatus)
                .getText();
    }

    public void clickRestart() {

        driver.findElement(restartBtn)
                .click();
    }

    public void clickHome() {

        driver.findElement(homeLink)
                .click();
    }
}