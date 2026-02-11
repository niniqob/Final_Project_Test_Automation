package com.testautomation.pages;

import org.openqa.selenium.By;

public class ProductDetailsPage {
    public final By infoBox = By.cssSelector(".product-information");
    public final By productName = By.cssSelector(".product-information h2");
    public final By productPrice = By.cssSelector(".product-information span span");
    public final By productCategory = By.xpath("//div[contains(@class,'product-information')]//p[contains(normalize-space(.),'Category')]");
    public final By availability = By.xpath("//div[contains(@class,'product-information')]//p[contains(normalize-space(.),'Availability')]");
    public final By condition    = By.xpath("//div[contains(@class,'product-information')]//p[contains(normalize-space(.),'Condition')]");
    public final By brand        = By.xpath("//div[contains(@class,'product-information')]//p[contains(normalize-space(.),'Brand')]");
}
