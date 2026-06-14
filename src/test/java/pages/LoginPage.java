package pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.RouteConstants;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//input[@type='email']")
    private WebElement usernameField;

    @FindBy(xpath = "//input[@type='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[contains(@class,'btn-danger')]")
    private WebElement loginButton;

    @FindBy(className = "swal2-popup")
    private WebElement swalPopup;

    @FindBy(className = "swal2-html-container")
    private WebElement swalMessage;

    @FindBy(className = "swal2-confirm")
    private WebElement swalConfirmButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void navigateTo() {
        driver.get(RouteConstants.LOGIN_PAGE_URL);
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOf(usernameField));
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordField));
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }

    public void waitForPopup() {
        wait.until(ExpectedConditions.visibilityOf(swalPopup));
    }

    public String getErrorMessage() {
        wait.until(ExpectedConditions.visibilityOf(swalPopup));
        return swalMessage.getText();
    }

    public void dismissPopup() {
        swalConfirmButton.click();
    }
}
