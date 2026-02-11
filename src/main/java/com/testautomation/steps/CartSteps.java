package com.testautomation.steps;

import com.testautomation.pages.CartPage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CartSteps {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final CartPage cartPage;

    public CartSteps(WebDriver driver) {
        this.driver = driver;
        this.cartPage = new CartPage();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Verify Cart page is opened")
    public CartSteps assertCartOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartPage.shoppingCartHeader));
        return this;
    }

    @Step("Verify product exists in cart")
    public CartSteps assertProductExists() {
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(cartPage.cartRow)).isDisplayed(),
                "No product row found in cart!"
        );
        return this;
    }
    @Step("Verify cart product quantity = {expectedQty}")
    public CartSteps assertQuantity(int expectedQty) {
        String qtyText = wait
                .until(ExpectedConditions.visibilityOfElementLocated(cartPage.productQuantity))
                .getText()
                .trim();

        Assert.assertEquals(
                qtyText,
                String.valueOf(expectedQty),
                "Expected quantity " + expectedQty + " but got: " + qtyText
        );
        return this;
    }

    @Step("Verify name/price/total are not empty")
    public CartSteps assertBasicDetailsNotEmpty() {
        String name = wait.until(ExpectedConditions.visibilityOfElementLocated(cartPage.productName)).getText().trim();
        String price = wait.until(ExpectedConditions.visibilityOfElementLocated(cartPage.productPrice)).getText().trim();
        String total = wait.until(ExpectedConditions.visibilityOfElementLocated(cartPage.productTotal)).getText().trim();

        Assert.assertFalse(name.isEmpty(), "Product name is empty!");
        Assert.assertFalse(price.isEmpty(), "Product price is empty!");
        Assert.assertFalse(total.isEmpty(), "Product total is empty!");
        return this;
    }
}
