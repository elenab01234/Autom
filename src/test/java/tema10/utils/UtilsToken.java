package tema10.utils;

import tema10.config.ConfigURL;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsNull.notNullValue;

public class UtilsToken {

    public static String getAccesToken(String username, String password) {
        String payload = "{\n" +
                "  \"username\": \"" + username + "\",\n" +
                "  \"password\": \"" + password + "\"\n" +
                "}";
        String accessToken = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                // POST https://dummyjson.com/auth/login
                .post(ConfigURL.DUMMY_DDMAIN + "/auth/login")
                .then()
                .statusCode(200)
                .body("accessToken", notNullValue())
                .extract()
                .path("accessToken");
        return accessToken;
    }
}