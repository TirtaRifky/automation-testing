package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LogoutSteps {

    @Given("I am logged in as {word}")
    public void i_am_logged_in_as(String role) {
    }

    @Given("I am logged in as a user")
    public void i_am_logged_in_as_a_user() {
    }

    @When("I click the logout button")
    public void i_click_the_logout_button() {
    }

    @When("I log out from the application")
    public void i_log_out_from_the_application() {
    }

    @Then("I should be redirected to the login page")
    public void i_should_be_redirected_to_the_login_page() {
    }

    @And("accessing internal {word} URLs without login should be denied")
    public void accessing_internal_urls_without_login_should_be_denied(String role) {
    }

    @And("I use the browser back button")
    public void i_use_the_browser_back_button() {
    }

    @Then("I should not be able to access the previous dashboard page")
    public void i_should_not_be_able_to_access_the_previous_dashboard_page() {
    }
}
