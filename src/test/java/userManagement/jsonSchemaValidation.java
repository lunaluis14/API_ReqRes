package userManagement;

import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;

public class jsonSchemaValidation
{
    @Test
    public void jsonSchemaValidation()
    {
        File schema = new File("resources/ExpectedSchema.json");
        RestAssured.baseURI = "https://reqres.in";
        given().
                when().get("/api/users?page=4&per_page=2").
                then().
                assertThat().statusCode(200).
                body(JsonSchemaValidator.matchesJsonSchema(schema));

    }
}
