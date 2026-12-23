package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class OrderConfirmationPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    // Locators: Order success banner
    private By completeHeader = By.className("complete-header");
    private By backHomeBtn = By.id("back-to-products");

    public OrderConfirmationPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver, 10);
    }

    public String getConfirmationMessage() {
        return waitUtils.waitForElementVisible(completeHeader).getText();
    }

    public boolean isBackHomeButtonDisplayed() {
        return waitUtils.waitForElementVisible(backHomeBtn).isDisplayed();
    }
}