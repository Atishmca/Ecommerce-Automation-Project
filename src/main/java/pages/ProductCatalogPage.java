package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

public class ProductCatalogPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    // Locators: Flipkart/Amazon style product list & cart container
    private By productItems = By.className("inventory_item");
    private By productNames = By.className("inventory_item_name");
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");

    public ProductCatalogPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver, 10);
    }

    // Saare products ke count get karna
    public int getProductCount() {
        waitUtils.waitForElementVisible(productItems);
        return driver.findElements(productItems).size();
    }

    // Kisi bhi specific product ko uske naam se Cart mein add karna
    public void addProductToCartByName(String targetProductName) {
        List<WebElement> items = driver.findElements(productItems);

        for (WebElement item : items) {
            String name = item.findElement(By.className("inventory_item_name")).getText();
            if (name.equalsIgnoreCase(targetProductName)) {
                // Us specific product ka "Add to cart" button click karna
                item.findElement(By.xpath(".//button[contains(text(),'Add to cart')]")).click();
                break;
            }
        }
    }

    // Cart badge ka count read karna (Amazon/Flipkart header cart icon count)
    public int getCartItemCount() {
        try {
            String count = waitUtils.waitForElementVisible(cartBadge).getText();
            return Integer.parseInt(count);
        } catch (Exception e) {
            return 0; // Agar cart empty hai
        }
    }

    // Cart icon click karke CartPage par navigate karna
    public CartPage clickCartIcon() {
        waitUtils.waitForElementClickable(cartIcon).click();
        return new CartPage(driver);
    }
}