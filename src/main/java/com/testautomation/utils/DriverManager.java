package com.testautomation.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public final class DriverManager {

    private DriverManager() {}

    public static WebDriver createChromeDriver(boolean headless) {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + createUniqueProfileDir());

        if (headless) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1600,900");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-extensions");
        options.addArguments("--remote-allow-origins=*");

        return new ChromeDriver(options);
    }

    private static String createUniqueProfileDir() {
        try {
            Path dir = Files.createTempDirectory("chrome-profile-" + UUID.randomUUID());
            dir.toFile().deleteOnExit();
            return dir.toAbsolutePath().toString();
        } catch (Exception e) {
            return System.getProperty("java.io.tmpdir") + "/chrome-profile-" + UUID.randomUUID();
        }
    }
}
