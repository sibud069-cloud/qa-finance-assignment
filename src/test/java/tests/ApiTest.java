package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiTest {

    @Test
    public void getPostTest() {

        Response response =
                RestAssured
                        .given()
                        .when()
                        .get("https://jsonplaceholder.typicode.com/posts/1");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
    }

    @Test
    public void createPostTest() {

        String requestBody = """
                {
                  "title":"QA Test",
                  "body":"Automation",
                  "userId":1
                }
                """;

        Response response =
                RestAssured
                        .given()
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .post("https://jsonplaceholder.typicode.com/posts");

        Assert.assertEquals(response.getStatusCode(), 201);
    }

    @Test
    public void invalidEndpointTest() {

        Response response =
                RestAssured
                        .given()
                        .when()
                        .get("https://jsonplaceholder.typicode.com/posts/999999");

        Assert.assertEquals(response.getStatusCode(), 404);
    }
}