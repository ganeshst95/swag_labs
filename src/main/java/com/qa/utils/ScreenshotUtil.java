package com.qa.utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtil {

    /** Takes a screenshot, saves it as PNG under screenshots/, returns the file path. */
    public static String takeScreenshot(WebDriver driver, String name) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String dest = "screenshots/" + name + "_" + System.currentTimeMillis() + ".png";
        try {
            FileHandler.copy(src, new File(dest));
        } catch (IOException e) {
            throw new RuntimeException("Could not save screenshot: " + dest, e);
        }
        return dest;
    }
}
