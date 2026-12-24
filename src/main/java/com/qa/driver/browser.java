package com.qa.driver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class browser {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome" -> driver.set(new ChromeDriver());
            case "firefox" -> driver.set(new FirefoxDriver());
            case "edge" -> driver.set(new EdgeDriver());
            default -> throw new IllegalArgumentException("Unknown browser: " + browser);
        }
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}