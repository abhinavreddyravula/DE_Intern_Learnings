package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class QuizPage extends BasePage {

    public QuizPage(WebDriver driver) {
        super(driver);
    }

    By questionText = By.id("questionText");

    By option1 = By.id("option1");

    By option2 = By.id("option2");

    By option3 = By.id("option3");

    By option4 = By.id("option4");

    By nextBtn = By.id("nextBtn");

    By quitLink = By.id("quitLink");

    public String getQuestion() {

        return driver.findElement(questionText)
                .getText();
    }

    public void selectOption1() {

        driver.findElement(option1)
                .click();
    }

    public void selectOption2() {

        driver.findElement(option2)
                .click();
    }

    public void selectOption3() {

        driver.findElement(option3)
                .click();
    }

    public void selectOption4() {

        driver.findElement(option4)
                .click();
    }

    public void clickNext() {

        driver.findElement(nextBtn)
                .click();
    }

    public void clickQuit() {

        driver.findElement(quitLink)
                .click();
    }
}