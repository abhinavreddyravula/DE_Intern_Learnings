package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    By nameTextbox = By.id("name");
    By maleRadio = By.id("male");
    By javaCheckbox = By.id("java");
    By seleniumCheckbox = By.id("selenium");
    By levelDropdown = By.id("level");
    By startButton = By.id("startQuizBtn");

    public void enterName(String name) {
        driver.findElement(nameTextbox).sendKeys(name);
    }

    public void selectGender() {
        driver.findElement(maleRadio).click();
    }

    public void selectSkills() {
        driver.findElement(javaCheckbox).click();
        driver.findElement(seleniumCheckbox).click();
    }

    public void selectLevel() {

        Select level =
                new Select(driver.findElement(levelDropdown));

        level.selectByVisibleText("Beginner");
    }

    public void startQuiz() {
        driver.findElement(startButton).click();
    }
}