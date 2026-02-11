package com.testautomation.pages;

import org.openqa.selenium.By;

public class CartPage {

    public final By shoppingCartHeader = By.cssSelector("li.active");
    public final By cartRow = By.cssSelector("tr[id^='product-']");
    public final By productQuantity = By.cssSelector("td.cart_quantity button");
    public final By productName = By.cssSelector("td.cart_description h4 a");
    public final By productPrice = By.cssSelector("td.cart_price p");
    public final By productTotal = By.cssSelector("td.cart_total p");

}
