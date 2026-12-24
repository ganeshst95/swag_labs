package com.qa.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    public static String get(String key) {
        Properties prop = new Properties();

        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
            prop.load(fis);
        } catch (Exception e) {
            throw new RuntimeException("Could not read config.properties", e);
        }
        return prop.getProperty(key);
    }
}
