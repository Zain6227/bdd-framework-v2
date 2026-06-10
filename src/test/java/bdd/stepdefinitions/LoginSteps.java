package bdd.stepdefinitions;

import drivers.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginSteps {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

@Given("user launches application")
public void user_launches_application() {

    DriverFactory.getDriver()
            .get(ConfigReader.get("url"));

    System.out.println(
            "Title: "
            + DriverFactory.getDriver().getTitle());

    System.out.println(
            "URL: "
            + DriverFactory.getDriver().getCurrentUrl());

    loginPage =
            new LoginPage(DriverFactory.getDriver());
}

@When("user logs in with username {string} and password {string}")
public void user_logs_in_with_username_and_password(
        String username,
        String password) {

    loginPage.enterUsername(username);
    loginPage.enterPassword(password);
    loginPage.clickSubmit();
}


@Then("login result should be {string}")
public void login_result_should_be(String result) {

    if (result.equalsIgnoreCase("success")) {

        dashboardPage =
                new DashboardPage(
                        DriverFactory.getDriver());

        assertTrue(
                dashboardPage.getPageText()
                        .contains(
                                "Logged In Successfully"));

    } else {

        String actualErrorMessage =
                loginPage.getErrorMessage();

        assertTrue(
                actualErrorMessage
                        .contains("invalid"));
    }
}
}