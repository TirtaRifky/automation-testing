package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private WebDriver driver;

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
    }

    public void enterUsername(String username) {
    }

    public void enterPassword(String password) {
    }

    public void clickLogin() {
    }

    public String getErrorMessage() {
        return null;
    }
}
