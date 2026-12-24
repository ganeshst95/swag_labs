package com.qa.utils;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import com.qa.driver.DriverFactory;

public class WaitUtil {

    private static WebDriverWait wait() {
        return new WebDriverWait(DriverFactory.getDriver(),
                Duration.ofSeconds(ConfigReader.getInt("explicit.wait")));
    }

    public static WebElement visible(WebElement element) {
        return wait().until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement clickable(WebElement element) {
        return wait().until(ExpectedConditions.elementToBeClickable(element));
    }
}