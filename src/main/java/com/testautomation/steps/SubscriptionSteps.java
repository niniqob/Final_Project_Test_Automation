package com.testautomation.steps;

import com.testautomation.pages.HomePage;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class SubscriptionSteps {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final HomePage homePage;

    public SubscriptionSteps(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.homePage = new HomePage();
    }

    @Step("Scroll to Subscription section")
    public SubscriptionSteps scrollToSubscription() {
        WebElement header = wait.until(ExpectedConditions.presenceOfElementLocated(homePage.subscriptionHeader));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", header);
        wait.until(ExpectedConditions.visibilityOf(header));
        return this;
    }

    @Step("Subscribe with email: {email}")
    public SubscriptionSteps subscribe(String email) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(homePage.subscriptionEmailInput));
        input.clear();
        input.sendKeys(email);

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(homePage.subscriptionButton));
        safeClick(btn);

        return this;
    }

    @Step("Assert subscription success message is visible")
    public SubscriptionSteps assertSubscribedSuccessfully() {
        WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(homePage.subscriptionSuccessAlert));
        String msg = alert.getText().trim().toLowerCase();

        Assert.assertTrue(msg.contains("successfully subscribed"),
                "Subscription success message not found! Actual: " + alert.getText());

        return this;
    }


    private void safeClick(WebElement element) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
            element.click();
        } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

}
