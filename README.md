# E-Commerce Automation Testing Framework

A hybrid UI & API Test Automation Framework built using **Java, Selenium WebDriver, TestNG, Maven, Apache POI, REST Assured, and ExtentReports** following the **Page Object Model (POM)** design pattern.

## Tech Stack & Tools
- **Language:** Java (JDK 17+)
- **Build & Dependency Tool:** Maven (`pom.xml`)
- **UI Automation:** Selenium WebDriver
- **API Automation:** REST Assured
- **Test Framework:** TestNG 7.10.1
- **Data-Driven Testing:** Apache POI (`testdata.xlsx`)
- **Reporting:** ExtentReports (with automatic failure screenshots)
- **IDE:** Eclipse

## Project Structure
```text
EcommerceAutomationProject/
├── src/main/java/
│   ├── pages/                  # Page Object classes (Login, Catalog, Cart, Checkout, OrderConfirmation)
│   └── utils/                  # Reusable utilities (DriverFactory, WaitUtils, ExcelUtils, ScreenshotUtils)
├── src/main/resources/
│   └── config.properties       # Environment & browser configuration
├── src/test/java/
│   ├── base/                   # BaseTest setup & teardown
│   ├── listeners/              # TestListener for ExtentReports & failure screenshots
│   └── tests/                  # UI & API test classes (Login, Catalog, Cart, E2E Order, ApiTest)
├── src/test/resources/
│   ├── testdata/testdata.xlsx  # Excel test data for Data-Driven Login tests
│   └── testng.xml              # Regression test suite runner
└── pom.xml                     # Maven dependencies


Test Coverage (9/9 Passing)
LoginTest (Data-Driven via Excel): Validates login behavior across multiple user scenarios (standard_user, locked_out_user, problem_user, and invalid password).
ProductCatalogTest: Verifies product catalog loading and add-to-cart functionality.
CartTest: Verifies selected products appear accurately in the cart (with StaleElementReferenceException handling).
EndToEndOrderTest: Automates the complete checkout and order confirmation workflow on SauceDemo.
ApiTest (REST Assured): Verifies GET /products/1 API status code (200) and response payload using Fake Store API.

How to Run the Tests
Option 1: From Eclipse IDE
Open the project in Eclipse and run Maven > Update Project if needed.
Right-click on src/test/resources/testng.xml.
Select Run As > TestNG Suite.

Option 2: From Terminal (Maven)
mvn clean test

Reports
After execution, refresh the project folder and open:
reports/Ecommerce_Execution_Report.html