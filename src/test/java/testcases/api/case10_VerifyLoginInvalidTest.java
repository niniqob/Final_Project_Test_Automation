package testcases.api;

import com.testautomation.utils.ApiLogger;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseApiTest;

import static io.restassured.RestAssured.given;

public class case10_VerifyLoginInvalidTest extends BaseApiTest {
    @Test
    public void verifyLoginInvalid() {
        Response response =
                given()
                        .filter(ApiLogger.allureFilter())
                        .contentType("application/x-www-form-urlencoded; charset=UTF-8")
                        .formParam("email", "no_user_" + System.currentTimeMillis() + "@mail.com")
                        .formParam("password", "wrong")
                        .when()
                        .post("/api/verifyLogin")
                        .then()
                        .statusCode(200)
                        .log().all()
                        .extract().response();
        String json = toJsonFromHtmlBody(response.getBody().asString());
        JsonPath jp = new JsonPath(json);
        Assert.assertEquals(jp.getInt("responseCode"), 404, "responseCode must be 404 for invalid login");
        String message = jp.getString("message");
        Assert.assertTrue(message != null && (message.toLowerCase().contains("not found") || message.toLowerCase().contains("invalid")),
                "message should mention not found/invalid, actual: " + message);
    }
}
