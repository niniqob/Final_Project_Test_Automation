package Base;

import com.testautomation.utils.ApiLogger;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseApiTest {

    @BeforeClass
    public void setupBaseUri() {
        RestAssured.baseURI = "https://automationexercise.com";
    }
    protected String toJsonFromHtmlBody(String rawBody) {
        return rawBody
                .replaceAll("(?s).*<body>", "")
                .replaceAll("</body>.*", "")
                .trim();
    }

    protected AllureRestAssured allureFilter() {
        return ApiLogger.allureFilter();
    }
}
