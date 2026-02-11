package com.testautomation.pages;

import org.openqa.selenium.By;

public class HomePage {

    public final By loginLink = By.xpath("//a[@href='/login']");
    public final By logoutLink = By.xpath("//a[@href='/logout']");
    public final By loggedInAsText = By.xpath("//a[contains(.,'Logged in as')]");
    public final By productsLink = By.xpath("//a[@href='/products']");
    public final By subscriptionHeader = By.xpath("//h2[contains(translate(.,'subscription','SUBSCRIPTION'),'SUBSCRIPTION')]");
    public final By subscriptionEmailInput = By.id("susbscribe_email");
    public final By subscriptionButton = By.id("subscribe");
    public final By subscriptionSuccessAlert =
            By.xpath("//div[contains(@class,'alert-success') and contains(.,'successfully subscribed')]");
}

