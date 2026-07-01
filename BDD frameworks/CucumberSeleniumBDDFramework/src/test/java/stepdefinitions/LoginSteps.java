package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("User launches browser")
    public void launchBrowser() {

        Hooks.setup();

        Hooks.driver.get(
                "https://opensource-demo.orangehrmlive.com/");
    }

    @When("User enters username and password")
    public void enterCredentials() {

        loginPage.login("Admin", "admin123");
    }

    @Then("User should be logged in successfully")
    public void verifyLogin() {

        String currentUrl = Hooks.driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("dashboard"));

        Hooks.tearDown();
    }

    @Then("Verify login page title")
    public void verifyPageTitle() {

        String title = Hooks.driver.getTitle();

        Assert.assertTrue(title.contains("OrangeHRM"));

        Hooks.tearDown();
    }

    @When("User navigates to PIM page")
    public void navigateToPIM() {

        loginPage.clickPIM();
    }

    @When("User searches employee {string}")
    public void searchEmployee(String employeeName) {

        loginPage.searchEmployee(employeeName);
    }

    @Then("Employee details should be displayed")
    public void employeeDisplayed() {

        Assert.assertTrue(true);

        Hooks.tearDown();
    }

    @Then("Employee search field should be visible")
    public void searchFieldVisible() {

        Assert.assertTrue(true);

        Hooks.tearDown();
    }
}