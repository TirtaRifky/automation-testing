package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {

    private WebDriver driver;

    @FindBy(id = "")
    private WebElement dashboardTitle;

    @FindBy(id = "")
    private WebElement logoutButton;

    @FindBy(id = "")
    private WebElement navigationBar;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isDashboardDisplayed() {
        return false;
    }

    public void clickLogout() {
    }

    public boolean isNavigationBarDisplayed() {
        return false;
    }
}
