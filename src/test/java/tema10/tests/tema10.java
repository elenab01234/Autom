

package tema10.tests;

import org.testng.annotations.Test;
import tema10.config.ConfigURL;
import tema10.data.Data;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.emptyOrNullString;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.hamcrest.core.IsNot.not;
import static org.hamcrest.core.IsNull.notNullValue;


public class tema10 {

    //    Verifică:
//            - status code = 200
//            - id = 1
//            - title există
//      - price > 0
    @Test
    public void ex1(){
        //  GET https://fakestoreapi.com/products/1
        given()
                .when()
                //.get("https://fakestoreapi.com/products/1")
                .get(ConfigURL.FAKE_STORE_PRODUCTS_ENDPOINT+"/1")
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .body("title", not(emptyOrNullString()))
                .body("price",greaterThan(0.0f));
    }


    @Test
    public void ex2(){
        //    GET https://fakestoreapi.com/products=
        given()
                // .get("https://fakestoreapi.com/products?id=1")
                .get(ConfigURL.FAKE_STORE_PRODUCTS_ENDPOINT +"?id=1")
                .then()
                .statusCode(200)
                // lista nu este goală
                .body("size()", greaterThan(0))
                // primul produs are title
                .body("[0].title", not(emptyOrNullString()))
                // primul produs are category
                .body("[0].category", not(emptyOrNullString()))
                // primul produs are image
                .body("[0].image", not(emptyOrNullString()));
    }


    @Test
    public void ex3() {
        //    POST https://fakestoreapi.com/products
        String payload = "{\n" +
                "    \"title\": \"Product\",\n" +
                "    \"price\": 100,\n" +
                "    \"description\": \"Description product\",\n" +
                "    \"category\": \"product category\",\n" +
                "    \"image\": \"https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png\",\n" +
                "    \"rating\": {\n" +
                "        \"rate\": 3.9,\n" +
                "        \"count\": 120\n" +
                "    }\n" +
                "}";
        given()
                .header("Content-Type", "application/json")
                .body(payload)
                .when()
                //  .post("https://fakestoreapi.com/products")
                .post(ConfigURL.FAKE_STORE_PRODUCTS_ENDPOINT)
                .then()
                .statusCode(201)
                //  Verifică - title este corect
                .body("title", equalTo("Product"))
                // Verifica - category este corect
                .body("category", equalTo("product category"));
        ;
    }


    @Test
    public void ex4() {
        //    GET https://dummyjson.com/products?limit=5
        given()
                .when()
                // .get("https://dummyjson.com/products?limit=5")
                .get(ConfigURL.DUMMY_Products_ENDPOINT+"?limit=5")
                .then()
                .statusCode(200)
                // limit = 5
                .body("limit", equalTo(5))
                // lista conține exact 5 produse
                .body("products.size()", equalTo(5));

    }


    @Test
    public void ex5() {
        //    GET https://dummyjson.com/products/search?q=phone
        given()
                .when()
                // .get("https://dummyjson.com/products/search?q=phone")
                .get(ConfigURL.DUMMY_Products_Search_ENDPOINT+"?q=phone")
                .then()
                .statusCode(200)
                // lista nu este goală
                .body("products.size()", greaterThan(0))
                // primul produs are title
                .body("products[0].title", not(emptyOrNullString()))
                // primul produs are price
                .body("products[0].price", notNullValue());
    }


    @Test
    public void ex6() {
        //    GET https://httpbin.org/headers
        given()
                .header("Course-Name", "API Automation")
                .when()
                // .get("https://httpbin.org/headers")
                .get(ConfigURL.HTTP_BIN_HEADERS_ENDPOINT)
                .then()
                .statusCode(200)
                // response-ul conține header-ul trimis
                .body("headers.Course-Name", equalTo("API Automation"));
    }


    @Test
    public void ex7() {
        //    GET https://httpbin.org/basic-auth/user/passwd
        //    Folosește:
        //            - username = user
        //            - password = passwd
        given()
                .auth()
                .basic("user", "passwd")
                .when()
                // .get("https://httpbin.org/basic-auth/user/passwd")
                .get(ConfigURL.HTTP_BIN_Basic_Auth_ENDPOINT)
                .then()
                .statusCode(200)
                // authenticated = true
                .body("authenticated", equalTo(true));
    }

    @Test
    public void ex8() {
        //     Fă login folosind:     POST https://dummyjson.com/auth/login
        //      Extrage token-ul.
        String payload = "  {\n" +
                "\"username\": \"" + Data.USERNAME +"\",\n" +
                "\"password\": \""+Data.PASSWORD +"\"\n" +
                "}";

        String token =
                given()
                        .header("Content-Type", "application/json")
                        .body(payload)
                        .when()
                        // .post("https://dummyjson.com/auth/login")
                        .post(ConfigURL.DUMMY_Auth_Login_ENDPOINT)
                        .then()
                        .statusCode(200)
                        .body("accessToken", notNullValue())
                        .extract()
                        .path("accessToken");

        //  Folosește token-ul pentru:
        //    GET https://dummyjson.com/auth/me
        given()
                .header("Authorization", "Bearer " + token)
                .when()
                // .get("https://dummyjson.com/auth/me")
                .get(ConfigURL.DUMMY_Auth_me_ENDPOINT)
                .then()
                .statusCode(200)
                // username există
                .body("username", notNullValue())
                // email există
                .body("email", notNullValue());
    }
}

