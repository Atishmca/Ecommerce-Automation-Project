package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class DriverFactory {

    private static Properties properties;
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    // config.properties load karne ke liye
    public static Properties initProperties() {
        properties = new Properties();
        try {
            FileInputStream ip = new FileInputStream("src/main/resources/config.properties");
            properties.load(ip);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return properties;
    }

    // WebDriver initialize karne ke liye
    public static WebDriver initDriver() {
        if (properties == null) {
            initProperties();
        }

        String browserName = properties.getProperty("browser", "chrome").toLowerCase();

        switch (browserName) {
            case "chrome":
                tlDriver.set(new ChromeDriver());
                break;
            case "firefox":
                tlDriver.set(new FirefoxDriver());
                break;
            case "edge":
                tlDriver.set(new EdgeDriver());
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }

        getDriver().manage().window().maximize();
        int implicitWait = Integer.parseInt(properties.getProperty("implicit.wait", "10"));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        getDriver().get(properties.getProperty("url"));

        return getDriver();
    }

    // Har thread ka isolated driver return karta hai
    public static synchronized WebDriver getDriver() {
        return tlDriver.get();
    }

    // Driver close karne ke liye
    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            tlDriver.remove();
        }
    }
}