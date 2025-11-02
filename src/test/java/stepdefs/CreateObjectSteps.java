package stepdefs;

import api.helpers.UserApi;
import api.pojo.RestfulObject;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

public class CreateObjectSteps {

    private Response response;
    private RestfulObject requestObject;
    private RestfulObject createdObject;

    @Given("user sends Get Request")
    public void testCreateObject() {
        Map<String, Object> data = new HashMap<>();
        data.put("type", "example");
        data.put("category", "test");

        requestObject = new RestfulObject("Sample Object", data);
        UserApi api = new UserApi();

        response = api.createObject(requestObject);
        Assert.assertEquals(response.getStatusCode(), 200);

        createdObject = response.as(RestfulObject.class);
        System.out.println("Actual name: " + createdObject.getName());
        System.out.println("Expected name: " + requestObject.getName());

        Assert.assertEquals(createdObject.getName(), requestObject.getName());
        Assert.assertEquals(createdObject.getData(), requestObject.getData());
    }

    @When("user sends Post Request")
    public void testCreateMacBookProObject() {
        Map<String, Object> data = new HashMap<>();
        data.put("year", 2019);
        data.put("price", 1849.99);
        data.put("CPU model", "Intel Core i9");
        data.put("Hard disk size", "1 TB");

        requestObject = new RestfulObject("Apple MacBook Pro 16", data);
        UserApi api = new UserApi();

        response = api.createObject(requestObject);
        Assert.assertEquals(response.getStatusCode(), 200);

        createdObject = response.as(RestfulObject.class);
        Assert.assertEquals(createdObject.getName(), requestObject.getName());
        Assert.assertEquals(createdObject.getData(), requestObject.getData());

        System.out.println("Created object ID: " + createdObject.getId());
    }

}