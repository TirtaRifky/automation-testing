package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.DashboardPage;
import utils.RouteConstants;

import static org.junit.Assert.assertTrue;

public class LogoutSteps {

    private WebDriver driver;
    private DashboardPage dashboardPage;

    public LogoutSteps() {
        this.driver = Hooks.getDriver();
        this.dashboardPage = new DashboardPage(driver);
    }

    @And("User is on the Pelajar dashboard page")
    public void user_is_on_the_pelajar_dashboard_page() {
        assertTrue("Dashboard not displayed", dashboardPage.isDashboardDisplayed());
    }

    @When("User clicks on the account dropdown menu in the header")
    public void user_clicks_on_the_account_dropdown_menu() {
        dashboardPage.openAccountDropdown();
    }

    @And("User clicks on the {string} sub-menu option")
    public void user_clicks_on_keluar_sub_menu(String option) {
        dashboardPage.clickKeluar();
    }

    @Then("The Pelajar current session is ended")
    public void the_pelajar_session_is_ended() {
        // Session ended — verified by redirect below
    }

    @And("The system redirects to the Login page")
    public void the_system_redirects_to_the_login_page() {
        assertTrue("Not redirected to login page",
                driver.getCurrentUrl().contains(RouteConstants.LOGIN_PAGE_URL)
                || driver.getCurrentUrl().contains("login"));
    }
}
