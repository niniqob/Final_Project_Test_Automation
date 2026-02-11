package com.testautomation.pages;

import org.openqa.selenium.By;

public class LoginPage {

    public final By signupNameInput = By.xpath("//input[@data-qa='signup-name']");
    public final By signupEmailInput = By.xpath("//input[@data-qa='signup-email']");
    public final By signupButton = By.xpath("//button[@data-qa='signup-button']");
    public final By loginEmailInput = By.xpath("//input[@data-qa='login-email']");
    public final By loginPasswordInput = By.xpath("//input[@data-qa='login-password']");
    public By loginButton =By.cssSelector("button[data-qa='login-button']");
    public By loginErrorText =  By.xpath("//p[text()='Your email or password is incorrect!']");
    public final By genderMrRadio = By.id("id_gender1"); // Mr
    public final By passwordInput = By.xpath("//input[@data-qa='password']");
    public final By firstNameInput = By.xpath("//input[@data-qa='first_name']");
    public final By lastNameInput = By.xpath("//input[@data-qa='last_name']");
    public final By addressInput = By.xpath("//input[@data-qa='address']");
    public final By stateInput = By.xpath("//input[@data-qa='state']");
    public final By cityInput = By.xpath("//input[@data-qa='city']");
    public final By zipcodeInput = By.xpath("//input[@data-qa='zipcode']");
    public final By mobileNumberInput = By.xpath("//input[@data-qa='mobile_number']");
    public final By countryDropdown = By.xpath("//select[@data-qa='country']");
    public final By createAccountButton = By.xpath("//button[@data-qa='create-account']");
    public final By continueButton = By.xpath("//a[@data-qa='continue-button']");
    public final By alreadyCreatedUserText =
            By.xpath("//p[contains(.,'Email Address already exist')]");
}
