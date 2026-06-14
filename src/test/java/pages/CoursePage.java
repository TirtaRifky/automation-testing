package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoursePage {

    private WebDriver driver;

    // TODO: Ganti "" dengan locator dari inspeksi web
    @FindBy(id = "")
    private WebElement daftarButton;

    @FindBy(id = "")
    private WebElement registrationCodeField;

    @FindBy(id = "")
    private WebElement submitButton;

    @FindBy(id = "")
    private WebElement successMessage;

    @FindBy(id = "")
    private WebElement errorMessage;

    public CoursePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickDaftarButton() {
        daftarButton.click();
    }

    public void enterRegistrationCode(String code) {
        registrationCodeField.sendKeys(code);
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }
}
