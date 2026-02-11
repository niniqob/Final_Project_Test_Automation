package com.testautomation.steps;

import com.testautomation.pages.LoginPage;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginSteps {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final LoginPage loginPage;

    public LoginSteps(WebDriver driver) {
        this.driver = driver;
        this.loginPage = new LoginPage();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Fill Signup name '{name}' and email '{email}'")
    public LoginSteps registerNewUser(String name, String email) {
        WebElement nameEl = wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.signupNameInput));
        WebElement emailEl = wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.signupEmailInput));

        nameEl.clear();
        nameEl.sendKeys(name);

        emailEl.clear();
        emailEl.sendKeys(email);

        Assert.assertFalse(nameEl.getAttribute("value").isEmpty(), "Signup name must be filled");
        Assert.assertFalse(emailEl.getAttribute("value").isEmpty(), "Signup email must be filled");

        return this;
    }

    @Step("Press Sign Up button")
    public LoginSteps pressSignUp() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(loginPage.signupButton));
        safeClick(btn);
        return this;
    }
    @Step("Login with email '{email}' and password")
    public LoginSteps login(String email, String password) {
        WebElement emailEl = wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.loginEmailInput));
        WebElement passEl = wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.loginPasswordInput));

        emailEl.clear();
        emailEl.sendKeys(email);

        passEl.clear();
        passEl.sendKeys(password);

        Assert.assertFalse(emailEl.getAttribute("value").isEmpty(), "Login email must be filled");
        Assert.assertFalse(passEl.getAttribute("value").isEmpty(), "Login password must be filled");

        return this;
    }

    @Step("Press Login button")
    public LoginSteps pressLoginButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(loginPage.loginButton));
        safeClick(btn);
        return this;
    }
    @Step("Assert login error message is visible")
    public LoginSteps assertLoginError() {
        String msg = wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.loginErrorText)).getText();
        Assert.assertTrue(msg.toLowerCase().contains("incorrect"),
                "Expected invalid login message, but got: " + msg);
        return this;
    }

    @Step("Fill registration form data")
    public LoginSteps fillRegistrationData(String password, String firstName, String lastName,
                                           String address, String state, String city,
                                           String zipcode, String mobileNumber) {

        wait.until(ExpectedConditions.elementToBeClickable(loginPage.genderMrRadio)).click();

        WebElement passEl = wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.passwordInput));
        passEl.clear();
        passEl.sendKeys(password);

        type(loginPage.firstNameInput, firstName);
        type(loginPage.lastNameInput, lastName);
        type(loginPage.addressInput, address);
        type(loginPage.stateInput, state);
        type(loginPage.cityInput, city);
        type(loginPage.zipcodeInput, zipcode);
        type(loginPage.mobileNumberInput, mobileNumber);
        Assert.assertFalse(passEl.getAttribute("value").isEmpty(), "Password must be filled");
        Assert.assertFalse(driver.findElement(loginPage.firstNameInput).getAttribute("value").isEmpty(), "First name must be filled");
        Assert.assertFalse(driver.findElement(loginPage.mobileNumberInput).getAttribute("value").isEmpty(), "Mobile must be filled");

        return this;
    }

    @Step("Select country '{country}'")
    public LoginSteps selectCountry(String country) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(loginPage.countryDropdown));
        safeClick(dropdown);

        By option = By.xpath("//select[@data-qa='country']/option[@value='" + country + "']");
        WebElement optionEl = wait.until(ExpectedConditions.presenceOfElementLocated(option));
        safeClick(optionEl);

        return this;
    }

    @Step("Submit registration (Create Account)")
    public LoginSteps submitRegistration() {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(loginPage.createAccountButton));
        wait.until(ExpectedConditions.elementToBeClickable(btn));
        safeClick(btn);
        return this;
    }

    @Step("Press Continue")
    public LoginSteps pressContinue() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(loginPage.continueButton));
        safeClick(btn);
        return this;
    }

    @Step("Assert already created user error message is visible")
    public LoginSteps assertAlreadyCreatedUserMessage() {
        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(loginPage.alreadyCreatedUserText)).getText();
        Assert.assertTrue(message.toLowerCase().contains("already exist"),
                "Expected 'already exist' message, but got: " + message);
        return this;
    }
    private void type(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(value);
    }

    private void safeClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(element));

        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (StaleElementReferenceException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }
}
