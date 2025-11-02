package api.helpers;

import api.pojo.RestfulObject;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {

    public Response createObject(RestfulObject object) {
        RestAssured.baseURI = "https://api.restful-api.dev";

        return given()
                .header("Content-Type", "application/json")
                .body(object)
                .when()
                .post("/objects");
    }

    public Response getObject(String objectId) {
        RestAssured.baseURI = "https://api.restful-api.dev";

        return given()
                .header("Content-Type", "application/json")
                .when()
                .get("/objects/" + objectId);
    }

    public Response updatedObject(RestfulObject object){
    RestAssured.baseURI = "https://api.restful-api.dev";
        return given()
                .header("Content-Type", "application/json")
                .body(object)
                .when()
                .post("/objects/");

    }
}