package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    @Given("I am on the JTKLearn login page")
    public void i_am_on_the_jtklearn_login_page() {
    }

    @When("I enter valid {word} username and password")
    public void i_enter_valid_user_username_and_password(String role) {
    }

    @When("I enter invalid {word} username or password")
    public void i_enter_invalid_user_username_or_password(String role) {
    }

    @And("I click the login button")
    public void i_click_the_login_button() {
    }

    @Then("I should be redirected to the {word} dashboard")
    public void i_should_be_redirected_to_the_dashboard(String role) {
    }

    @Then("I should see an error message indicating login failure")
    public void i_should_see_an_error_message_indicating_login_failure() {
    }

    @And("the navigation bar should display correctly")
    public void the_navigation_bar_should_display_correctly() {
    }
}
