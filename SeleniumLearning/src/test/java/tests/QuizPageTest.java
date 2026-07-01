package tests;

import config.BrowserSetup;
import org.openqa.selenium.WebDriver;
import pages.QuizPage;

public class QuizPageTest {

    public static void main(String[] args)
            throws InterruptedException {

        BrowserSetup setup =
                new BrowserSetup();

        WebDriver driver =
                setup.launchBrowser();

        driver.get("file:///C:/Users/Abhinav/Desktop/SeleniumLearning/QuizApp/QuizPage.html");

        QuizPage page =
                new QuizPage(driver);

        System.out.println(
                page.getQuestion());

        page.selectOption2();

        Thread.sleep(2000);

        page.clickNext();

        Thread.sleep(3000);

        driver.quit();
    }
}