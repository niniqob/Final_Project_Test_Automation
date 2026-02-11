package com.testautomation.steps;

import com.testautomation.pages.ProductPage;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ProductsSteps {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final ProductPage productsPage;

    public ProductsSteps(WebDriver driver) {
        this.driver = driver;
        this.productsPage = new ProductPage();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Verify Products page is opened (ALL PRODUCTS visible)")
    public ProductsSteps assertProductsPageOpened() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(productsPage.allProductsHeader));
        Assert.assertTrue(header.getText().trim().toLowerCase().contains("all products"),
                "Products page header is not visible. Found: " + header.getText());
        return this;
    }

    @Step("Add first product to cart (data-product-id=1)")
    public ProductsSteps addFirstProductToCart() {
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(productsPage.firstProductAddToCartBtn));
        safeClick(addBtn);
        return this;
    }

    @Step("Open cart from modal (View Cart)")
    public ProductsSteps openCartFromModal() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productsPage.cartModal));
        WebElement viewCart = wait.until(ExpectedConditions.elementToBeClickable(productsPage.viewCartLink));
        safeClick(viewCart);

        wait.until(ExpectedConditions.or(
                ExpectedConditions.invisibilityOfElementLocated(productsPage.cartModal),
                ExpectedConditions.urlContains("/view_cart")
        ));
        return this;
    }

    @Step("Search for product: {productName}")
    public ProductsSteps searchForProduct(String productName) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(productsPage.searchInput));
        input.clear();
        input.sendKeys(productName);

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(productsPage.searchButton));
        safeClick(btn);

        return this;
    }

    @Step("Assert searched products header is visible")
    public ProductsSteps assertSearchedProductsHeaderVisible() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(productsPage.searchedProductsHeader));
        Assert.assertTrue(header.isDisplayed(), "'SEARCHED PRODUCTS' header is not visible!");
        return this;
    }

    @Step("Assert product '{productName}' is visible in results")
    public ProductsSteps assertProductVisibleInResults(String productName) {
        WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(
                productsPage.productNameInResults(productName)
        ));
        Assert.assertTrue(product.isDisplayed(), "Product is not visible in search results: " + productName);
        return this;
    }


    @Step("Verify products list is visible")
    public ProductsSteps verifyProductsListIsVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productsPage.productsList));
        return this;
    }

    @Step("Open first product View Product page")
    public ProductsSteps openFirstProductDetails() {
        WebElement viewBtn = wait.until(ExpectedConditions.elementToBeClickable(productsPage.firstProductViewBtn));
        safeClick(viewBtn);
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
