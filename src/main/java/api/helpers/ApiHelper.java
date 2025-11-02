package api.helpers;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiHelper {
    public Response getUser(String id) {
        return RestAssured.given()
                .baseUri("https://api.example.com")
                .when()
                .get("/users/" + id);
    }
}
