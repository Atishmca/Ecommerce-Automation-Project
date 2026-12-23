package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductCatalogPage;

import java.util.List;

public class CartTest extends BaseTest {

    @Test(description = "Verify that selected product is present inside cart")
    public void testSelectedProductInCart() {
        LoginPage loginPage = new LoginPage(driver);
        ProductCatalogPage catalogPage = loginPage.loginAsValidUser("standard_user", "secret_sauce");

        String expectedProduct = "Sauce Labs Backpack";
        catalogPage.addProductToCartByName(expectedProduct);

        CartPage cartPage = catalogPage.clickCartIcon();
        List<String> itemsInCart = cartPage.getCartItemNames();

        Assert.assertTrue(itemsInCart.contains(expectedProduct), 
                "Added product cart mein display nahi ho raha hai!");
    }
}