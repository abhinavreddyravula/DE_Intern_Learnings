package tests;

import config.BrowserSetup;
import org.openqa.selenium.WebDriver;
import pages.HomePage;

public class HomePageTest {

    public static void main(String[] args) throws InterruptedException {

        BrowserSetup setup = new BrowserSetup();

        WebDriver driver = setup.launchBrowser();

        driver.get("file:///C:/Users/Abhinav/Desktop/SeleniumLearning/QuizApp/HomePage.html");

        HomePage page = new HomePage(driver);

        page.enterName("Abhinav");

        page.selectGender();

        page.selectSkills();

        page.selectLevel();

        Thread.sleep(3000);

        page.startQuiz();

        Thread.sleep(3000);

        driver.quit();
    }
}