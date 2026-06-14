package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoursePage {

    private WebDriver driver;

    @FindBy(id = "")
    private WebElement courseList;

    @FindBy(id = "")
    private WebElement lanjutkanKursusButton;

    @FindBy(id = "")
    private WebElement registrationCodeField;

    @FindBy(id = "")
    private WebElement submitRegistrationButton;

    @FindBy(id = "")
    private WebElement successMessage;

    @FindBy(id = "")
    private WebElement errorMessage;

    public CoursePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToCourseList() {
    }

    public void clickLanjutkanKursus() {
    }

    public void enterRegistrationCode(String code) {
    }

    public void submitRegistration() {
    }

    public String getSuccessMessage() {
        return null;
    }

    public String getErrorMessage() {
        return null;
    }
}
