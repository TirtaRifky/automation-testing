package pages;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = "li.nav-name.dropdown a.nav-link")
    private WebElement accountDropdown;

    @FindBy(css = "button.dropdown-button")
    private WebElement keluarOption;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isDashboardDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(accountDropdown));
        return accountDropdown.isDisplayed();
    }

    public void openAccountDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(accountDropdown));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", accountDropdown);
    }

    public void clickKeluar() {
        wait.until(ExpectedConditions.visibilityOf(keluarOption));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", keluarOption);
    }

    public boolean isNavigationBarDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(accountDropdown));
        return accountDropdown.isDisplayed();
    }
}
