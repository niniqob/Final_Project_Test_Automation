package com.testautomation.steps;

import com.testautomation.pages.ContactPage;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ContactSteps {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final ContactPage contactPage;

    public ContactSteps(WebDriver driver) {
        this.driver = driver;
        this.contactPage = new ContactPage();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Open Contact Us page")
    public ContactSteps openContactUs() {
        driver.get("https://automationexercise.com/contact_us");
        return this;
    }

    @Step("Assert Contact Us page opened (GET IN TOUCH visible)")
    public ContactSteps assertContactUsOpened() {
        try {
            WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(contactPage.getInTouchHeader));
            Assert.assertTrue(header.isDisplayed(), "GET IN TOUCH header is not visible!");
        } catch (TimeoutException e) {
            Assert.fail("Contact Us page not opened. Current URL: " + driver.getCurrentUrl());
        }
        return this;
    }

    @Step("Fill contact form: name={name}, email={email}, subject={subject}")
    public ContactSteps fillForm(String name, String email, String subject, String message) {
        safeType(contactPage.nameInput, name);
        safeType(contactPage.emailInput, email);
        safeType(contactPage.subjectInput, subject);
        safeType(contactPage.messageTextArea, message);
        return this;
    }

    @Step("Upload file: {absolutePath}")
    public ContactSteps uploadFile(String absolutePath) {
        WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(contactPage.uploadFileInput));
        fileInput.sendKeys(absolutePath);
        return this;
    }

    @Step("Submit contact form and accept alert if appears")
    public ContactSteps submitAndAcceptAlert() {
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(contactPage.submitBtn));
        safeClick(submit);

        try {
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            alert.accept();
        } catch (TimeoutException ignored) {
        }
        return this;
    }

    @Step("Assert success message contains: {expectedText}")
    public ContactSteps assertSuccessMessage(String expectedText) {
        WebElement success = wait.until(ExpectedConditions.visibilityOfElementLocated(contactPage.successAlert));
        String text = success.getText().trim();

        Assert.assertTrue(text.toLowerCase().contains(expectedText.toLowerCase()),
                "Expected success message to contain: '" + expectedText + "' but got: '" + text + "'");
        return this;
    }

    @Step("Click Home button and assert user is on home page")
    public ContactSteps clickHomeAndAssert() {
        WebElement homeBtn = wait.until(ExpectedConditions.elementToBeClickable(contactPage.homeBtn));
        safeClick(homeBtn);

        wait.until(ExpectedConditions.urlToBe("https://automationexercise.com/"));
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/",
                "User is not redirected to Home page!");
        return this;
    }

    private void safeClick(WebElement element) {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", element
            );
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    private void safeType(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(value);
    }
}
