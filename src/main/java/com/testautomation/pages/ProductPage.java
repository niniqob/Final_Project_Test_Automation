package com.testautomation.pages;

import org.openqa.selenium.By;

public class ProductPage {

    public final By allProductsHeader = By.cssSelector("h2.title.text-center");
    public final By firstProductAddToCartBtn = By.cssSelector("a.add-to-cart[data-product-id='1']");
    public final By cartModal = By.id("cartModal");
    public final By viewCartLink = By.cssSelector("#cartModal a[href='/view_cart']");
    public final By searchInput = By.id("search_product");
    public final By searchButton = By.id("submit_search");
    public final By searchedProductsHeader = By.xpath("//h2[contains(.,'Searched Products')]");
    public By productNameInResults(String productName) {
        return By.xpath("//*[contains(@class,'productinfo')]//p[normalize-space()='" + productName + "']");


    }
    public final By productsList = By.cssSelector(".features_items");
    public final By firstProductViewBtn = By.cssSelector("a[href='/product_details/1']");

}
