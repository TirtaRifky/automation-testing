package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {

    private WebDriver driver;

    // TODO: Ganti "" dengan locator dari inspeksi web
    @FindBy(id = "")
    private WebElement accountDropdown;

    @FindBy(id = "")
    private WebElement keluarOption;

    @FindBy(id = "")
    private WebElement navigationBar;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isDashboardDisplayed() {
        return navigationBar.isDisplayed();
    }

    public void openAccountDropdown() {
        accountDropdown.click();
    }

    public void clickKeluar() {
        keluarOption.click();
    }

    public boolean isNavigationBarDisplayed() {
        return navigationBar.isDisplayed();
    }
}
