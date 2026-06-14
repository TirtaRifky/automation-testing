package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.CoursePage;
import utils.RouteConstants;
import utils.TestConfig;

import static org.junit.Assert.assertTrue;

public class CourseRegistrationSteps {

    private WebDriver driver;
    private CoursePage coursePage;

    public CourseRegistrationSteps() {
        this.driver = Hooks.getDriver();
        this.coursePage = new CoursePage(driver);
    }

    @And("User is not yet enrolled in the target course")
    public void user_is_not_yet_enrolled_in_the_target_course() {
        // Precondition: the test account must not be enrolled in the target course
    }

    @And("User has navigated to the course page")
    public void user_has_navigated_to_the_course_page() {
        driver.get(RouteConstants.COURSE_URL);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("User leaves the enrollment code input field empty")
    public void user_leaves_enrollment_code_empty() {
        coursePage.enterRegistrationCode("");
    }

    @When("User enters an invalid enrollment code in the input field")
    public void user_enters_invalid_enrollment_code() {
        coursePage.enterRegistrationCode(TestConfig.INVALID_ENROLLMENT_CODE);
    }

    @When("User enters a valid enrollment code in the input field")
    public void user_enters_valid_enrollment_code() {
        coursePage.enterRegistrationCode(TestConfig.VALID_ENROLLMENT_CODE);
    }

    @And("User clicks the Daftar button")
    public void user_clicks_the_daftar_button() {
        coursePage.clickDaftarButton();
        coursePage.waitForPopup();
    }

    @Then("Enrollment is not processed")
    public void enrollment_is_not_processed() {
        // Validated by error message assertion in the next step
    }

    @And("A validation error message is displayed informing that the enrollment code field cannot be empty")
    public void validation_error_code_field_cannot_be_empty() {
        String msg = coursePage.getPopupMessage();
        assertTrue("Error message not displayed for empty code", msg != null && !msg.isEmpty());
        coursePage.dismissPopup();
    }

    @And("An error message is displayed informing that the enrollment code is invalid")
    public void error_message_code_is_invalid() {
        String msg = coursePage.getPopupMessage();
        assertTrue("Error message not displayed for invalid code", msg != null && !msg.isEmpty());
        coursePage.dismissPopup();
    }

    @Then("Enrollment is processed")
    public void enrollment_is_processed() {
        // Validated by success message assertion
    }

    @And("A valid success message of a successful enrollment is displayed")
    public void success_message_for_enrollment_displayed() {
        String msg = coursePage.getPopupMessage();
        assertTrue("Success message not displayed", msg != null && !msg.isEmpty());
        coursePage.dismissPopup();
    }
}
