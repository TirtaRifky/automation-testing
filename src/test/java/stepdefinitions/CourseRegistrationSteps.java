package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CourseRegistrationSteps {

    @Given("I am logged in as a registered Pelajar")
    public void i_am_logged_in_as_a_registered_pelajar() {
    }

    @Given("I am logged in as an unregistered Pelajar")
    public void i_am_logged_in_as_an_unregistered_pelajar() {
    }

    @When("I navigate to the course list")
    public void i_navigate_to_the_course_list() {
    }

    @When("I navigate to the course registration form")
    public void i_navigate_to_the_course_registration_form() {
    }

    @And("I click the {string} button for an enrolled course")
    public void i_click_the_button_for_an_enrolled_course(String buttonLabel) {
    }

    @And("I submit the form without entering any code")
    public void i_submit_the_form_without_entering_any_code() {
    }

    @And("I enter an invalid registration code")
    public void i_enter_an_invalid_registration_code() {
    }

    @And("I enter a valid registration code for a course without materials")
    public void i_enter_a_valid_registration_code_for_a_course_without_materials() {
    }

    @And("I enter a valid registration code for a course with materials")
    public void i_enter_a_valid_registration_code_for_a_course_with_materials() {
    }

    @And("I submit the form")
    public void i_submit_the_form() {
    }

    @Then("I should be taken to the course learning page")
    public void i_should_be_taken_to_the_course_learning_page() {
    }

    @Then("I should see a validation error message")
    public void i_should_see_a_validation_error_message() {
    }

    @Then("I should see an error message indicating the code is invalid")
    public void i_should_see_an_error_message_indicating_the_code_is_invalid() {
    }

    @Then("I should see a message indicating the course has no materials yet")
    public void i_should_see_a_message_indicating_the_course_has_no_materials_yet() {
    }

    @Then("I should be successfully enrolled and redirected to the course page")
    public void i_should_be_successfully_enrolled_and_redirected_to_the_course_page() {
    }
}
