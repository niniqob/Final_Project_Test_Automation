package testcases.api;

import com.testautomation.utils.ApiLogger;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseApiTest;

import static io.restassured.RestAssured.given;

public class case9_VerifyLoginDeleteMethodTest extends BaseApiTest {

    @Test
    public void verifyLoginDeleteMethod() {
        Response response =
                given()
                        .filter(ApiLogger.allureFilter())
                        .when()
                        .delete("/api/verifyLogin")
                        .then()
                        .statusCode(200)
                        .log().all()
                        .extract().response();
        String json = toJsonFromHtmlBody(response.getBody().asString());
        JsonPath jp = new JsonPath(json);
        Assert.assertEquals(jp.getInt("responseCode"), 405, "responseCode must be 405 for DELETE verifyLogin");
        String message = jp.getString("message");
        Assert.assertTrue(message != null && message.toLowerCase().contains("not supported"),
                "message should mention 'not supported', actual: " + message);
    }
}
