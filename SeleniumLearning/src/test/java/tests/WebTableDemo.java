package tests;

import config.BrowserSetup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WebTableDemo {

    public static void main(String[] args) {

        BrowserSetup setup = new BrowserSetup();

        WebDriver driver = setup.launchBrowser();

        driver.get(
                "https://demo.guru99.com/test/web-table-element.php");

        List<WebElement> rows =
                driver.findElements(
                        By.xpath("//table/tbody/tr"));

        System.out.println(
                "Total Rows : "
                        + rows.size());

        List<WebElement> columns =
                driver.findElements(
                        By.xpath("//table/thead/tr/th"));

        System.out.println(
                "Total Columns : "
                        + columns.size());

        System.out.println(
                "\n===== TABLE DATA =====");

        for (int i = 1; i <= rows.size(); i++) {

            List<WebElement> rowData =
                    driver.findElements(
                            By.xpath("//table/tbody/tr[" + i + "]/td"));

            for (WebElement cell : rowData) {

                System.out.print(
                        cell.getText() + " | ");
            }

            System.out.println();
        }

        driver.quit();
    }
}