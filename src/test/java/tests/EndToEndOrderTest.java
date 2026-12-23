package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class EndToEndOrderTest extends BaseTest {

    @Test(description = "Complete E2E workflow: Login to Order Placement")
    public void testCompleteE2EOrderFlow() {
        // 1. Login
        LoginPage loginPage = new LoginPage(driver);
        ProductCatalogPage catalogPage = loginPage.loginAsValidUser("standard_user", "secret_sauce");

        // 2. Select & Add Product
        String targetItem = "Sauce Labs Backpack";
        catalogPage.addProductToCartByName(targetItem);
        Assert.assertEquals(catalogPage.getCartItemCount(), 1);

        // 3. Move to Cart
        CartPage cartPage = catalogPage.clickCartIcon();
        Assert.assertTrue(cartPage.getCartItemNames().contains(targetItem));

        // 4. Proceed to Checkout
        CheckoutPage checkoutPage = cartPage.clickCheckout();

        // 5. Enter Customer Delivery Details
        checkoutPage.enterShippingDetails("Rahul", "Sharma", "560001");

        // 6. Verify total is visible & Place order
        String totalAmount = checkoutPage.getGrandTotalText();
        Assert.assertTrue(totalAmount.contains("$"), "Total price summary display nahi hui!");

        OrderConfirmationPage orderConfirmPage = checkoutPage.clickFinish();

        // 7. Verify Order Confirmation Header
        String successMsg = orderConfirmPage.getConfirmationMessage();
        Assert.assertEquals(successMsg, "Thank you for your order!", 
                "Order success confirmation header match nahi hua!");
        Assert.assertTrue(orderConfirmPage.isBackHomeButtonDisplayed(), 
                "Back home button render nahi hua!");
    }
}