package config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserSetup {

    public WebDriver launchBrowser() {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options =
                new ChromeOptions();

        WebDriver driver =
                new ChromeDriver(options);

        driver.manage().window().maximize();

        return driver;
    }
}