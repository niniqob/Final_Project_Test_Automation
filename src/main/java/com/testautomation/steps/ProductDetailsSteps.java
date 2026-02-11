package com.testautomation.steps;

import com.testautomation.pages.ProductDetailsPage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ProductDetailsSteps {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final ProductDetailsPage page;

    public ProductDetailsSteps(WebDriver driver) {
        this.driver = driver;
        this.page = new ProductDetailsPage();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Step("Verify product details page is opened")
    public ProductDetailsSteps assertDetailsPageOpened() {
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(page.infoBox));
        Assert.assertTrue(box.isDisplayed(), "Product details info box is not visible!");
        return this;
    }

    @Step("Verify product name is visible and not empty")
    public ProductDetailsSteps assertNameVisible() {
        String name = wait.until(ExpectedConditions.visibilityOfElementLocated(page.productName)).getText().trim();
        Assert.assertFalse(name.isEmpty(), "Product name is empty!");
        return this;
    }

    @Step("Verify product price is visible and not empty")
    public ProductDetailsSteps assertPriceVisible() {
        String price = wait.until(ExpectedConditions.visibilityOfElementLocated(page.productPrice)).getText().trim();
        Assert.assertFalse(price.isEmpty(), "Product price is empty!");
        return this;
    }

    @Step("Verify Category/Availability/Condition/Brand are visible")
    public ProductDetailsSteps assertMetaInfoVisible() {
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(page.productCategory)).isDisplayed(),
                "Category is not visible!");
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(page.availability)).isDisplayed(),
                "Availability is not visible!");
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(page.condition)).isDisplayed(),
                "Condition is not visible!");
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(page.brand)).isDisplayed(),
                "Brand is not visible!");
        return this;
    }

    @Step("Verify all product details are visible")
    public ProductDetailsSteps assertAllDetailsVisible() {
        return assertDetailsPageOpened()
                .assertNameVisible()
                .assertPriceVisible()
                .assertMetaInfoVisible();
    }
}
