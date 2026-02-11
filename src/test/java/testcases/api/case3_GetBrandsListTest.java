package testcases.api;

import com.testautomation.utils.ApiLogger;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseApiTest;

import java.util.List;

import static io.restassured.RestAssured.given;

public class case3_GetBrandsListTest extends BaseApiTest {

    @Test
    public void getBrandsList() {
        Response response =
                given()
                        .filter(ApiLogger.allureFilter())
                        .when()
                        .get("/api/brandsList")
                        .then()
                        .statusCode(200)
                        .log().all()
                        .extract().response();
        String json = toJsonFromHtmlBody(response.getBody().asString());
        JsonPath jp = new JsonPath(json);
        Assert.assertEquals(jp.getInt("responseCode"), 200, "responseCode must be 200");
        List<?> brands = jp.getList("brands");
        Assert.assertNotNull(brands, "brands must not be null");
        Assert.assertTrue(brands.size() > 0, "brands must not be empty");
    }
}
