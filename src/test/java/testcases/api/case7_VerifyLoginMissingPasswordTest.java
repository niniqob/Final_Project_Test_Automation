package testcases.api;

import com.testautomation.utils.ApiLogger;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseApiTest;

import static io.restassured.RestAssured.given;

public class case7_VerifyLoginMissingPasswordTest extends BaseApiTest {

    @Test
    public void verifyLoginMissingPassword() {
        Response response =
                given()
                        .filter(ApiLogger.allureFilter())
                        .contentType("application/x-www-form-urlencoded; charset=UTF-8")
                        .formParam("email", "example@mail.com")
                        .when()
                        .post("/api/verifyLogin")
                        .then()
                        .statusCode(200)
                        .log().all()
                        .extract().response();
        String json = toJsonFromHtmlBody(response.getBody().asString());
        JsonPath jp = new JsonPath(json);
        Assert.assertEquals(jp.getInt("responseCode"), 400, "responseCode must be 400 when password missing");
        String message = jp.getString("message");
        Assert.assertTrue(message != null && message.toLowerCase().contains("missing"),
                "message should mention 'missing', actual: " + message);
    }
}
