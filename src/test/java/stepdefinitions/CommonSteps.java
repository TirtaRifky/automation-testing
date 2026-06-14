package stepdefinitions;

import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import utils.TestConfig;

public class CommonSteps {

    private WebDriver driver;
    private LoginPage loginPage;

    public CommonSteps() {
        this.driver = Hooks.getDriver();
        this.loginPage = new LoginPage(driver);
    }

    @Given("User is logged in as Pelajar")
    public void user_is_logged_in_as_pelajar() {
        loginPage.navigateTo();
        loginPage.enterUsername(TestConfig.STUDENT_EMAIL);
        loginPage.enterPassword(TestConfig.STUDENT_PASSWORD);
        loginPage.clickLogin();
    }
}
