package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.WaitUtils;

public class CartPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    // Locators
    private By cartItems = By.className("cart_item");
    private By cartItemNames = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver, 10);
    }

    // Cart mein mojud sabhi products ke naam list ke form mein get karna
    public List<String> getCartItemNames() {
        waitUtils.waitForElementVisible(cartItemNames);

        List<String> names = new ArrayList<>();
        for (int i = 0; i < 2; i++) { // Stale element se bachne ke liye safe retry
            try {
                names.clear();
                List<WebElement> items = driver.findElements(cartItemNames);
                for (WebElement item : items) {
                    names.add(item.getText());
                }
                break;
            } catch (StaleElementReferenceException e) {
                // DOM refresh hone par ek baar dubara elements fetch karega
            }
        }
        return names;
    }

    // Amazon/Flipkart style "Proceed to Checkout" button click
    public CheckoutPage clickCheckout() {
        waitUtils.waitForElementClickable(checkoutButton).click();
        return new CheckoutPage(driver);
    }
}
