package com.api.steps;

import com.api.base.BaseRequest;
import com.api.utils.EndpointConfigReader;
import com.api.utils.SchemaValidator;
import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class UserSteps {

    Response response;
    int userId;

    @Given("I create a new user")
    public void i_create_new_user() throws IOException {
        String body = new String(Files.readAllBytes(Paths.get("src/test/resources/data/user_post.json")));
        String endpoint = EndpointConfigReader.get("createUser");

        response = given()
                .spec(BaseRequest.getRequestSpec())
                .body(body)
                .when()
                .post(endpoint);

        response.prettyPrint();
        userId = response.jsonPath().getInt("id");
    }

    @Then("the user should be created successfully")
    public void user_should_be_created_successfully() {
        assertEquals(response.getStatusCode(), 201);
        SchemaValidator.validate(response.asString(), "src/test/resources/schema/user_schema.json");
    }

    @Given("I get user with ID {int}")
    public void i_get_user_with_id(Integer id) {
        String endpoint = EndpointConfigReader.get("getUser").replace("{id}", id.toString());

        response = given()
                .spec(BaseRequest.getRequestSpec())
                .when()
                .get(endpoint);

        response.prettyPrint();
    }

    @Then("the user details should be returned")
    public void user_details_should_be_returned() {
        assertEquals(response.getStatusCode(), 200);
        SchemaValidator.validate(response.asString(), "src/test/resources/schema/user_schema.json");
    }
}
