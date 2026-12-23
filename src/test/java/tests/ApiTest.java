package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiTest {

    @Test(description = "Verify GET Products API returns status 200 and valid data")
    public void testGetProductsApi() {
        // Public practice e-commerce API (Fake Store API)
        Response response = RestAssured
                .given()
                .baseUri("https://fakestoreapi.com")
                .when()
                .get("/products/1");

        // Status code aur response body verify karna
        int statusCode = response.getStatusCode();
        System.out.println("Status Code: " + statusCode);
        System.out.println("Product Title: " + response.jsonPath().getString("title"));

        Assert.assertEquals(statusCode, 200, "API status code 200 nahi aaya!");
        Assert.assertNotNull(response.jsonPath().getString("title"), "Product title empty hai!");
    }
}
