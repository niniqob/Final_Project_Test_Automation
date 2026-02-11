package com.testautomation.steps;

import com.testautomation.pages.HomePage;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class HomeSteps {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final HomePage homePage;

    public HomeSteps(WebDriver driver) {
        this.driver = driver;
        this.homePage = new HomePage();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Navigate to Home Page")
    public HomeSteps navigateToHomePage() {
        driver.get("https://automationexercise.com/");
        return this;
    }

    @Step("Press 'Signup / Login' button")
    public HomeSteps pressLoginButton() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(homePage.loginLink));
        safeClick(el);
        return this;
    }

    @Step("Go to Products page")
    public HomeSteps goToProducts() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(homePage.productsLink));
        safeClick(el);
        return this;
    }


    @Step("Press 'Products' button")
    public HomeSteps pressProductsButton() {
        return goToProducts();
    }

    @Step("Press Logout")
    public HomeSteps pressLogout() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(homePage.logoutLink));
        safeClick(el);
        return this;
    }

    @Step("Assert user is logged in (Logged in as visible)")
    public HomeSteps assertLoggedIn() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(homePage.loggedInAsText));
        String text = el.getText().trim().toLowerCase();
        Assert.assertTrue(text.contains("logged in as"),
                "Expected 'Logged in as' text, but got: " + el.getText());
        return this;
    }

    @Step("Assert user is logged out (Login link visible)")
    public HomeSteps assertLoggedOut() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(homePage.loginLink));
        Assert.assertTrue(el.isDisplayed(), "Login link is not visible after logout!");
        return this;
    }


    private void safeClick(WebElement element) {
        try {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }
}
