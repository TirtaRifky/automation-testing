package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.DashboardPage;
import pages.LoginPage;
import utils.TestConfig;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    public LoginSteps() {
        this.driver = Hooks.getDriver();
        this.loginPage = new LoginPage(driver);
        this.dashboardPage = new DashboardPage(driver);
    }

    @Given("User has navigated to the JTK Learn login page")
    public void user_has_navigated_to_the_login_page() {
        loginPage.navigateTo();
    }

    @When("User enters valid username and password")
    public void user_enters_valid_username_and_password() {
        loginPage.enterUsername(TestConfig.STUDENT_EMAIL);
        loginPage.enterPassword(TestConfig.STUDENT_PASSWORD);
    }

    @When("User leaves the username field empty")
    public void user_leaves_the_username_field_empty() {
        loginPage.enterUsername("");
    }

    @And("User enters a password")
    public void user_enters_a_password() {
        loginPage.enterPassword(TestConfig.STUDENT_PASSWORD);
    }

    @And("User clicks the login button")
    public void user_clicks_the_login_button() {
        loginPage.clickLogin();
    }

    @Then("User is navigated to the Pelajar dashboard page")
    public void user_is_navigated_to_the_pelajar_dashboard_page() {
        assertTrue("Dashboard not displayed", dashboardPage.isDashboardDisplayed());
    }

    @And("User can see the navigation bar for Pelajar role")
    public void user_can_see_the_navigation_bar_for_pelajar_role() {
        assertTrue("Navigation bar not displayed", dashboardPage.isNavigationBarDisplayed());
    }

    @Then("Login is unsuccessful")
    public void login_is_unsuccessful() {
        assertNotNull("No error message displayed", loginPage.getErrorMessage());
    }

    @And("A validation error message is displayed informing that the username field cannot be empty")
    public void a_validation_error_is_displayed_username_cannot_be_empty() {
        String msg = loginPage.getErrorMessage();
        assertTrue("Error message not displayed", msg != null && !msg.isEmpty());
        loginPage.dismissPopup();
    }
}
