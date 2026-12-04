package com.training.bdd.steps;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ShopSphereSteps {

    private Response response;

    private final String productBaseUrl = System.getProperty(
            "product.baseUrl",System.getenv().getOrDefault(
                    "PRODUCT_BASE_URL", "http://localhost:8081"
            )
    );

    private final String username = System.getProperty(
            "product.username",System.getenv().getOrDefault(
                    "PRODUCT_USERNAME", "alice"
            )
    );
    private final String password = System.getProperty(
            "product.password",System.getenv().getOrDefault(
                    "PRODUCT_PASSWORD", "pass123"
            )
    );


    private RequestSpecification productRequest(){
        return given()
                .auth().preemptive().basic(username, password)
                .contentType("application/json")
                .accept("application.json");
    }

    @Before
    public void beforeScenario(){
        response=null;
    }

    @Given("the product service is available")
    public void productServiceAvailable(){
        response = productRequest().get(productBaseUrl+"/product");
        assertEquals(200, response.statusCode());

    }

    @When("I retrieve the product catalogue")
    public void retrieveProductCatalogue(){
        response = productRequest().get(productBaseUrl+"/product");
    }

    @Then("the response status should be {int}")
    public void responseStatus(int expectedStatus){
        assertEquals(expectedStatus, response.statusCode());

    }
    @Then("the response should contain a product list")
    public void responseContainsProductList(){
        assertNotNull(response.jsonPath().getList("$"));
    }
}
