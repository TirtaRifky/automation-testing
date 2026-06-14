package pages;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CoursePage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(className = "button-enroll")
    private WebElement daftarButton;

    @FindBy(xpath = "//input[contains(@placeholder,'Kode')]")
    private WebElement registrationCodeField;

    @FindBy(xpath = "//div[contains(@class,'swal2-popup')]")
    private WebElement swalPopup;

    @FindBy(xpath = "//div[contains(@class,'swal2-html-container')]")
    private WebElement swalMessage;

    @FindBy(xpath = "//button[contains(@class,'swal2-confirm')]")
    private WebElement swalConfirmButton;

    public CoursePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void clickDaftarButton() {
        wait.until(ExpectedConditions.elementToBeClickable(daftarButton));
        try {
            daftarButton.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", daftarButton);
        }
    }

    public void enterRegistrationCode(String code) {
        wait.until(ExpectedConditions.visibilityOf(registrationCodeField));
        registrationCodeField.clear();
        registrationCodeField.sendKeys(code);
    }

    public void waitForPopup() {
        wait.until(ExpectedConditions.visibilityOf(swalPopup));
    }

    public String getPopupMessage() {
        return swalMessage.getText();
    }

    public void dismissPopup() {
        swalConfirmButton.click();
    }
}
