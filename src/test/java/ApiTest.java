import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

public class ApiTest {

    // Base URL of the public demo API we are testing against.
    // No API key or authentication is required for this service.
    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";

    @Test
    public void testGetSinglePost() {
        // given() -> prepare the request (base URL in this case)
        // when()  -> perform the action (a GET request to /posts/1)
        // then()  -> verify the response (status code, response time, body values)
        given()
                .baseUri(BASE_URL)
                .when()
                .get("/posts/1")
                .then()
                // HTTP Status Code check: 200 means the resource was found successfully.
                .statusCode(200)
                // Response time boundary check: the server must respond within 3000 ms.
                .time(lessThan(3000L))
                // Body payload checks: verify specific fields in the JSON response.
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .body("title", notNullValue());
    }

    @Test
    public void testCreateNewPost() {
        // A simple JSON payload we will send in the POST request body.
        String requestBody = "{ \"title\": \"i2i Academy Homework\", \"body\": \"Testing POST endpoint\", \"userId\": 1 }";

        given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                // HTTP Status Code check: 201 means a new resource was created.
                .statusCode(201)
                // Response time boundary check.
                .time(lessThan(3000L))
                // Body payload checks: the API should echo back what we sent,
                // plus assign a new id to the created resource.
                .body("title", equalTo("i2i Academy Homework"))
                .body("body", equalTo("Testing POST endpoint"))
                .body("userId", equalTo(1))
                .body("id", notNullValue());
    }
}