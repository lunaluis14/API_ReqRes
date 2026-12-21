package userManagement;

import core.StatusCode;
import core.baseTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import junit.framework.Assert;
import org.apache.commons.io.IOUtils;
import org.testng.annotations.Test;
import pojo.cityRequest;
import pojo.postRequestBody;
import utils.ExtentReport;
import utils.propertyReader;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class postUsers extends baseTest
{

    private static FileInputStream fileInputStreamMethod(String RequestBodyFile)
    {
        FileInputStream fileInputStreamedFile;
        try {
            fileInputStreamedFile = new FileInputStream(
                    new File(System.getProperty("user.dir") +
                    "/resources/testdata/" + RequestBodyFile + ".json"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        return fileInputStreamedFile;
    }

    //-----------------------------------With String-----------------------------------

    @Test
    public void validatePostWithString()
    {
        ExtentReport.extentlog = ExtentReport.extentreport.startTest("validatePostWithString",
                "Validate inputting body with Json file returns 201");// first parameter will be the name and second
        // Set base URI for the API
        RestAssured.baseURI = "https://reqres.in/api";
        String inputBody = "{\"name\":\"Morfeodiosdelsueño\",\"job\":\"liderdelamatrix\"}";

        // Authenticate and get an authorization token
        Response response = given()
                .headers("x-api-key", "free_user_3M4fcupBFftXo9liGnQ5CstiLgs")
                .header("Content-Type", "application/json")
                .body(inputBody)
                .when()
                .post("/users");
        assertEquals(response.getStatusCode(), StatusCode.CREATED.code);
        System.out.println(response.body().asString());
        assertTrue(response.body().asString().contains("Morfeodiosdelsueño"));
    }

    @Test
    public void validatePutWithString()
    {
        ExtentReport.extentlog = ExtentReport.extentreport.startTest("validatePutWithString",
                "Validate inputting body with Json file returns 201");
        // Set base URI for the API
        RestAssured.baseURI = "https://reqres.in/api";
        String inputBody = "{\"name\":\"Jorge\",\"job\":\"curioso\"}";

        // Authenticate and get an authorization token
        Response response = given()
                .headers("x-api-key", "free_user_3M4fcupBFftXo9liGnQ5CstiLgs")
                .header("Content-Type", "application/json")
                .body(inputBody)
                .when()
                .put("/users/11");
        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println(response.body().asString());
        assertTrue(response.body().asString().contains("Jorge"));
    }

    @Test
    public void validatePatchWithString()
    {
        ExtentReport.extentlog = ExtentReport.extentreport.startTest("validatePatchWithString",
                "Validate inputting body with Json file returns 201");
        // Set base URI for the API
        RestAssured.baseURI = "https://reqres.in/api";
        String inputBody = "{\"name\":\"Jorginho\"}";

        // Authenticate and get an authorization token
        Response response = given()
                .headers("x-api-key", "free_user_3M4fcupBFftXo9liGnQ5CstiLgs")
                .header("Content-Type", "application/json")
                .body(inputBody)
                .when()
                .patch("/users/11");
        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println(response.body().asString());
        assertTrue(response.body().asString().contains("Jorginho"));
    }

    //-----------------------------------With Json FIle-----------------------------------

    @Test
    public void validatePostWithJsonFile() throws IOException {

        ExtentReport.extentlog = ExtentReport.extentreport.startTest("validatePostWithJsonFile",
                "Validate inputting body with Json file returns 201");// first parameter will be the name and second
        // Set base URI for the API
        RestAssured.baseURI = "https://reqres.in/api";

        // Authenticate and get an authorization token
        Response response = given()
                .headers("x-api-key", "free_user_3M4fcupBFftXo9liGnQ5CstiLgs")
                .header("Content-Type", "application/json")
                .body(IOUtils.toString(fileInputStreamMethod("postRequestBody")))
                .when()
                .post("/users");
        assertEquals(response.getStatusCode(), StatusCode.CREATED.code);
        System.out.println(response.body().asString());
        assertTrue(response.body().asString().contains("Morfeo dios del sueño"));
    }

    @Test
    public void validatePutWithJsonFile() throws IOException {
        ExtentReport.extentlog = ExtentReport.extentreport.startTest("validatePutWithJsonFile",
                "Validate inputting body with Json file returns 201");
        // Set base URI for the API
        RestAssured.baseURI = "https://reqres.in/api";

        // Authenticate and get an authorization token
        Response response = given()
                .headers("x-api-key", "free_user_3M4fcupBFftXo9liGnQ5CstiLgs")
                .header("Content-Type", "application/json")
                .body(IOUtils.toString(fileInputStreamMethod("putRequestBody")))
                .when()
                .put("/users/11");
        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println(response.body().asString());
        assertTrue(response.body().asString().contains("Jorge"));
    }

    @Test
    public void validatePatchWithJsonFile() throws IOException {
        ExtentReport.extentlog = ExtentReport.extentreport.startTest("validatePatchWithJsonFile",
                "Validate inputting body with Json file returns 201");
        // Set base URI for the API
        RestAssured.baseURI = "https://reqres.in/api";

        // Authenticate and get an authorization token
        Response response = given()
                .headers("x-api-key", "free_user_3M4fcupBFftXo9liGnQ5CstiLgs")
                .header("Content-Type", "application/json")
                .body(IOUtils.toString(fileInputStreamMethod("patchRequestBody")))
                .when()
                .patch("/users/11");
        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println(response.body().asString());
        assertTrue(response.body().asString().contains("Aragorn"));
    }

    //-----------------------------------With Pojo-----------------------------------

    @Test
    public void validatePostWithPojo() throws IOException {

        ExtentReport.extentlog = ExtentReport.extentreport.startTest("validatePostWithPojo",
                "Validate inputting body with Pojo returns 201");// first parameter will be the name and second
        // Set base URI for the API
        RestAssured.baseURI = propertyReader.propertyReader("config.properties", "server");

        List<String> languageList = new ArrayList<>();
        languageList.add("Java");
        languageList.add("Python");

        cityRequest cityRequestB = new cityRequest();
        cityRequestB.setName("Bangalore");
        cityRequestB.setTemperature("30");
        cityRequest cityRequestD = new cityRequest();
        cityRequestD.setName("Dehli");
        cityRequestD.setTemperature("42");
        List<cityRequest> cityRequests = new ArrayList<>();
        cityRequests.add(cityRequestB);
        cityRequests.add(cityRequestD);

        postRequestBody postRequest = new postRequestBody();
        postRequest.setJob("lider");
        postRequest.setName("Morfeo");
        postRequest.setLanguages(languageList);
        postRequest.setCityRequestBody(cityRequests);

        // Authenticate and get an authorization token
        Response response = given()
                .headers("x-api-key", "free_user_3M4fcupBFftXo9liGnQ5CstiLgs")
                .header("Content-Type", "application/json")
                .body(postRequest)
                .when()
                .post("/users");
        assertEquals(response.getStatusCode(), StatusCode.CREATED.code);
        System.out.println(response.body().asString());
        assertTrue(response.body().asString().contains("Morfeo"));

        postRequestBody responseBody =response.as(postRequestBody.class);
        System.out.println(responseBody.getLanguages());
        System.out.println(responseBody.getCityRequestBody().get(0).getName());
        System.out.println(responseBody.getCityRequestBody().get(1).getTemperature());
    }

    @Test
    public void validatePatchWithPojo() throws IOException {

        String job = "El lider supremo";
        ExtentReport.extentlog = ExtentReport.extentreport.startTest("validatePatchWithPojo",
                "Validate inputting body with Pojo returns 200");// first parameter will be the name and second
        // Set base URI for the API
        RestAssured.baseURI = propertyReader.propertyReader("config.properties", "server");

        postRequestBody postRequest = new postRequestBody();
        postRequest.setJob(job);

        // Authenticate and get an authorization token
        Response response = given()
                .headers("x-api-key", "free_user_3M4fcupBFftXo9liGnQ5CstiLgs")
                .header("Content-Type", "application/json")
                .body(postRequest)
                .when()
                .patch("/users/11");
        assertEquals(response.getStatusCode(), StatusCode.SUCCESS.code);
        System.out.println(response.body().asString());

        postRequestBody responseBody =response.as(postRequestBody.class);
        String responseJob = responseBody.getJob();
        System.out.println("the job on the response is: " + responseJob);
        assertEquals(responseJob, job, "Response value is incorrrect ");
//        assertTrue(response.body().asString().contains("Aragorn"));
    }

}
