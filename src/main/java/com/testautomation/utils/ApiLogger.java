package com.testautomation.utils;


import io.qameta.allure.restassured.AllureRestAssured;

public class ApiLogger {
    public static AllureRestAssured allureFilter() {
        return new AllureRestAssured();
    }
}
