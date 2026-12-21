package userManagement;

import core.StatusCode;
import freemarker.core.ParseException;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.json.simple.JSONArray;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.SoftAssertionUtil;
import utils.SoftAssertionUtilForSingleton;
import utils.jsonReader;
import utils.propertyReader;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static junit.framework.Assert.assertEquals;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static utils.jsonReader.getJsonArray;

public class getUsers
{
    @Test
    public void getUserData()
    {
        RestAssured.baseURI = "https://reqres.in";
        given().
        when().get("/api/users?page=4&per_page=2").
        then().assertThat().statusCode(200);
    }

    @Test
    public void validateGetResponseBody()
    {
        RestAssured.baseURI = "https://reqres.in";
        given()
            .when().get("/api/users/2")
            .then()
            .assertThat()
            .statusCode(200)
            .body(not(isEmptyString()))
            .body("data",equalTo("janet.weaver@reqres.in"));
    }

    @Test
    public void validateResponseHasItems()
    {
        RestAssured.baseURI = "https://reqres.in";
        Response response = given()
                .queryParam("page" , 2)
                .when().get("/api/users")
                .then()
                .extract()
                .response();
        response.then().body("data", hasSize(6));
        response.then().body("data[0].first_name", is("Michael"));
    }

    @Test
    public void cueri()
    {
        RestAssured.baseURI = "https://reqres.in";
        Response response = given()
//                .headers(headers)
//                .headers("x-api-key", "free_user_3M4fcupBFftXo9liGnQ5CstiLgs")
//                .contentType("application/x-www-form-urlencoded")
                .header("x-api-key", "free_user_3M4fcupBFftXo9liGnQ5CstiLgs")
                .contentType(ContentType.URLENC)
                .formParam("name", "John Doe")
                .formParam("job", "Developer")

//                .queryParam("page" , 2)
//                .queryParam("per_page" , 3)
                .when().post("/api/users")
                .then()
                .statusCode(201)
                .extract()
                .response();
//        response.then().body("data", hasSize(3));
//        response.then().body("data[0].first_name", is("Eve"));
        System.out.println(response.body().toString());
        System.out.println("----------------------------------");
        response.then().body("name", is("John"));
    }

    @Test
    public void testGetUserListWithHeader()
    {
        RestAssured.baseURI = "https://reqres.in";
        Response response = given()
                .header("Content-Type", "application/json")
                .when().get("/api/users")
                .then()
                .statusCode(200)
                .extract()
                .response();

    }

    @Test
    public void testGetUserList() {
        // Set base URI for the API
        RestAssured.baseURI = "https://reqres.in/api";

        // Create a Map to hold headers
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", "Bearer <your_token_here>");

        // Send a GET request with headers
        Response response = given()
                .headers(headers)
                .header("x-api-key", "free_user_3M4fcupBFftXo9liGnQ5CstiLgs")
                .when()
                .get("/users?page=2")
                .then()
                .statusCode(200)
                .body("page", equalTo(2))
                .body("data[0].first_name", equalTo("Michael"))
                .extract()
                .response();
//                .body("data[0].last_name", equalTo("Holt"));
        Headers responseHeaders = response.getHeaders();
        for (Header h : responseHeaders) {

            if (h.getName().contains("Server")) {
                System.out.println(h.getName() + " : " + h.getValue());
                assertEquals(h.getValue(), "cloudflare");
            }
        }
    }
    @Test
    public void testCookies() {
        // Set up the base URL and path for the endpoint
        String baseUrl = "https://httpbin.org";
        String path = "/cookies";

        // Set up the cookies to send with the request
        Map<String, String> cookies = new HashMap<>();
        cookies.put("cookie1", "value1");
        cookies.put("cookie2", "value2");

        // Send the request with the cookies
        given()
                .cookies(cookies)
                .when()
                .get(baseUrl + path)
                .then()
                .statusCode(200)
                .body("cookies.cookie1", equalTo("value1"))
                .body("cookies.cookie2", equalTo("value2"));
    }
    @Test(description="validate 204 for Delete user",groups= {"RegressionSuite","B_User"})
    public void verifyStatusCodeDelete() throws IOException, ParseException, java.text.ParseException, org.json.simple.parser.ParseException {
        String serverAddress = propertyReader.propertyReader("config.properties", "server");
        Response resp = given().delete(serverAddress + "/users/2");
        assertEquals(resp.getStatusCode(), StatusCode.NO_CONTENT.code);
        System.out.println("***********************************PASS*******************************");
        System.out.println(jsonReader.getTestData("username"));
//        SoftAssert suave = new SoftAssert();
        SoftAssertionUtilForSingleton suave = new SoftAssertionUtilForSingleton();
        suave.assertTrue(true, "ss");
        suave.assertAll();
        System.out.println(jsonReader.getJsonArrayData("languages", 2));
        JSONArray jsonArray = getJsonArray("contact");
        Iterator<String> iterator = jsonArray.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    @DataProvider(name = "testdata")
    public Object[][] testData() {
        return new Object[][] {
                {"1", "John"},
                {"2", "Jane"},
                {"3", "Bob"}
        };
    }

    @Test(dataProvider = "testdata")
    @Parameters({"id", "name"})
    public void testEndpoint(String id, String name) {
        given()
                .param("id", id)
                .param("name", name)
                .when()
                .get("/endpoint")
                .then()
                .statusCode(200);
    }







}


