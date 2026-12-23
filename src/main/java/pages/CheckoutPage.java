package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    // Locators: Customer delivery info fields
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By itemTotalLabel = By.className("summary_subtotal_label");
    private By taxLabel = By.className("summary_tax_label");
    private By grandTotalLabel = By.className("summary_total_label");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver, 10);
    }

    // Step 1: Customer info enter karke continue dabana
    public void enterShippingDetails(String fName, String lName, String zip) {
        waitUtils.waitForElementVisible(firstNameField).sendKeys(fName);
        driver.findElement(lastNameField).sendKeys(lName);
        driver.findElement(postalCodeField).sendKeys(zip);
        waitUtils.waitForElementClickable(continueButton).click();
    }

    // Price summary calculation read karna
    public String getGrandTotalText() {
        return waitUtils.waitForElementVisible(grandTotalLabel).getText();
    }

    // Step 2: Order place karne ke liye 'Finish' button click karna
    public OrderConfirmationPage clickFinish() {
        waitUtils.waitForElementClickable(finishButton).click();
        return new OrderConfirmationPage(driver);
    }
}