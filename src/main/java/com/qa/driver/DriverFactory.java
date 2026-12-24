fpackage com.qa.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/** ThreadLocal driver so parallel tests each get their own browser. */
public class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static void initDriver(String browser, boolean headless) {
        WebDriver driver;
        switch (browser.toLowerCase()) {
            case "firefox" -> {
                FirefoxOptions fo = new FirefoxOptions();
                if (headless) {
					fo.addArguments("-headless");
				}
                driver = new FirefoxDriver(fo);
            }
            case "edge" -> driver = new EdgeDriver();
            default -> {
                ChromeOptions co = new ChromeOptions();
                co.addArguments("--start-maximized", "--disable-notifications");
                if (headless) {
					co.addArguments("--headless=new", "--window-size=1920,1080");
				}
                driver = new ChromeDriver(co);
            }
        }
        DRIVER.set(driver);
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
        }
    }
}
