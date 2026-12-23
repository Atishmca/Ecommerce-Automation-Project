package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ExcelUtils;

public class LoginTest extends BaseTest {

    // Excel file se data read karke TestNG ko dene wala DataProvider
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/testdata/testdata.xlsx";
        return ExcelUtils.getTestData(filePath, "LoginData");
    }

    @Test(dataProvider = "loginData", description = "Verify Login with multiple Excel test data sets")
    public void testLoginWithExcelData(String username, String password, String expectedResult) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        if (expectedResult.equalsIgnoreCase("success")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), 
                    "Valid user login fail ho gaya: " + username);
        } else {
            Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface"), 
                    "Invalid user par error message nahi aaya: " + username);
        }
    }
}
