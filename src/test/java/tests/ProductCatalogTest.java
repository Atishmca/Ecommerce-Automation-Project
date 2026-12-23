package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductCatalogPage;

public class ProductCatalogTest extends BaseTest {

    @Test(priority = 1, description = "Verify that products are displayed on catalog page")
    public void testProductCatalogLoad() {
        LoginPage loginPage = new LoginPage(driver);
        ProductCatalogPage catalogPage = loginPage.loginAsValidUser("standard_user", "secret_sauce");

        int totalProducts = catalogPage.getProductCount();
        Assert.assertTrue(totalProducts > 0, "Product catalog khali hai, koi item display nahi hua!");
    }

    @Test(priority = 2, description = "Verify adding product to cart updates the cart badge count")
    public void testAddProductToCart() {
        LoginPage loginPage = new LoginPage(driver);
        ProductCatalogPage catalogPage = loginPage.loginAsValidUser("standard_user", "secret_sauce");

        String targetProduct = "Sauce Labs Backpack";
        catalogPage.addProductToCartByName(targetProduct);

        int cartCount = catalogPage.getCartItemCount();
        Assert.assertEquals(cartCount, 1, "Product add karne ke baad cart badge count 1 nahi hua!");
    }
}