package testcases.api;

import com.testautomation.utils.ApiLogger;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import Base.BaseApiTest;

import java.util.List;

import static io.restassured.RestAssured.given;

public class case1_GetProductsListApiTest extends BaseApiTest {
    @Test
    public void getProductsList() {
        Response response =
                given()
                        .filter(ApiLogger.allureFilter())
                        .when()
                        .get("/api/productsList")
                        .then()
                        .statusCode(200)
                        .log().all()
                        .extract().response();
        String json = toJsonFromHtmlBody(response.getBody().asString());
        JsonPath jp = new JsonPath(json);
        Assert.assertEquals(jp.getInt("responseCode"), 200, "responseCode must be 200");
        List<?> products = jp.getList("products");
        Assert.assertNotNull(products, "products must not be null");
        Assert.assertTrue(products.size() > 0, "products must not be empty");
    }
}
