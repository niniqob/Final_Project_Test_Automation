package com.testautomation.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UiActions {
    private UiActions() {}

    public static void dismissOverlaysIfPresent(WebDriver driver) {
        try {
            String url = driver.getCurrentUrl();
            if (url == null || url.startsWith("about:")) return;
        } catch (Exception ignored) {}
    }

}
