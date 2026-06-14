package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.RouteConstants;

public class LoginPage {

    private WebDriver driver;

    // TODO: Ganti "" dengan locator dari inspeksi web
    @FindBy(id = "")
    private WebElement usernameField;

    @FindBy(id = "")
    private WebElement passwordField;

    @FindBy(id = "")
    private WebElement loginButton;

    @FindBy(id = "")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateTo() {
        driver.get(RouteConstants.LOGIN_PAGE_URL);
    }

    public void enterUsername(String username) {
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }
}
