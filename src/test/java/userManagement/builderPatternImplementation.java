package userManagement;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class builderPatternImplementation
{
    private RequestSpecification requestSpec;
    private ResponseSpecification responseSpec;

    public RequestSpecification requestBuilder(String baseUri, String contentType, String queryParam)
    {
        requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUri)
                .setContentType(contentType)
                .addQueryParam("userId", queryParam)
//                .addHeader("Authorization", "Bearer my-token")
                .build();
        return requestSpec;
    }

    @Test
    public void testRestAssuredNormalApproach() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        given()
                .contentType(ContentType.JSON)
                .queryParam("userId", "1")
//                .header("Authorization", "Bearer my-token")
                .when()
                .get("/posts")
                .then()
                .assertThat()
                .statusCode(200);
    }

    @Test(description = "test")
    public void testRestAssuredBuilderPattern() {

        requestSpec = requestBuilder("https://jsonplaceholder.typicode.com", "application/json", "1");

        given()
                .spec(requestSpec)
                .when()
                .get("/posts")
                .then()
                .spec(setResponseSpecificationBuilder(200, "application/json"));
    }

    private ResponseSpecification setResponseSpecificationBuilder(int statusCode, String contentType)
    {
//        ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder();
//        responseSpecBuilder.expectStatusCode(200);
//        responseSpecBuilder.expectContentType("application/json");
//        responseSpec = responseSpecBuilder.build();

        responseSpec = new ResponseSpecBuilder()
                .expectStatusCode(statusCode)
                .expectContentType(contentType)
                .build();

        return responseSpec;
    }


}
