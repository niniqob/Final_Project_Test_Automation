package com.testautomation.pages;

import org.openqa.selenium.By;

public class ContactPage {

    public final By getInTouchHeader = By.xpath("//h2[contains(.,'Get In Touch') or contains(.,'GET IN TOUCH')]");
    public final By nameInput = By.name("name");
    public final By emailInput = By.name("email");
    public final By subjectInput = By.name("subject");
    public final By messageTextArea = By.name("message");
    public final By uploadFileInput = By.name("upload_file");
    public final By submitBtn = By.name("submit");
    public final By successAlert = By.cssSelector("div.status.alert.alert-success");
    public final By homeBtn = By.cssSelector("a.btn.btn-success");
}
