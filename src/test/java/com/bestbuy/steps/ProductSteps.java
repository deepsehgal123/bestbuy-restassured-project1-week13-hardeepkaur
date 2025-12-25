package com.bestbuy.steps;

import com.bestbuy.UserInfo.ProductInfoSteps;
import com.bestbuy.constants.EndPoints;
import com.bestbuy.utils.TestUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Steps;

import static org.hamcrest.Matchers.equalTo;

public class ProductSteps {
    static String name = null;
    static String type = null;
    static int productID;
    static String productName;

    @Steps
    ProductInfoSteps steps;

    @Given("Best buy application is running")
    public void bestBuyApplicationIsRunning() {

    }

    @When("I create a new product by providing the information name {string} type {string} upc {string} description {string} manufacturer {string} model {string} url {string} image {string} price {string} shipping {string}")
    public void iCreateANewProductByProvidingTheInformationNameTypeUpcDescriptionManufacturerModelUrlImagePriceShipping(String _name, String _type, String _upc, String _description, String _manufacturer, String _model, String url, String image, String _price, String _shipping) {
        int price = Integer.parseInt(_price);
        int shipping = Integer.parseInt(_shipping);
        name = TestUtils.getRandomValue() + _name;
        type = TestUtils.getRandomValue() + _type;
        ValidatableResponse response = steps.createProduct(name, type, price, shipping, _upc, _description, _manufacturer, _model, url, image);
        response.log().all().statusCode(201);
        productID = response.extract().path("id");
        productName = response.extract().path("name");
    }

    @And("I update the product with information name {string} type {string} upc {string} description {string} manufacturer {string} model {string} url {string} image {string} price {string} shipping {string}")
    public void iUpdateTheProductWithInformationNameTypeUpcDescriptionManufacturerModelUrlImagePriceShipping(String _name, String type, String upc, String description, String manufacturer, String model, String url, String image, String price, String shipping) {
        int priceUpdated = Integer.parseInt(price);
        int shippingUpdated = Integer.parseInt(shipping);
        name = TestUtils.getRandomValue() + _name;
        name = name + "Updated";
        ValidatableResponse response = steps.updateProduct(name, type, priceUpdated, shippingUpdated, upc, description, manufacturer, model, EndPoints.URL, EndPoints.IMAGE, productID);
        response.log().all().statusCode(200);
        response.body("name", equalTo(name));
    }


    @Then("I verify that the product with name {string} is created")
    public void iVerifyThatTheProductWithNameIsCreated(String _name) {
        ValidatableResponse response = steps.getProductByID(productID);
        response.log().all().statusCode(200);
        response.body("name", equalTo(productName));
    }


    @Then("The product with name {string} is update successfully")
    public void theProductWithNameIsUpdateSuccessfully(String _name) {

    }

    @And("I delete the product that created with name {string}")
    public void iDeleteTheProductThatCreatedWithName(String arg0) {

    }

    @Then("The product deleted successfull from the application")
    public void theProductDeletedSuccessfullFromTheApplication() {
        ValidatableResponse response = steps.deleteProductByID(productID);
        response.log().all().statusCode(200);
        steps.getProductByID(productID).statusCode(404);
    }
}

