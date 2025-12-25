package com.bestbuy.UserInfo;

import com.bestbuy.constants.EndPoints;
import com.bestbuy.model.ProductPojo;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;

public class ProductInfoSteps {

    @Step
    public ValidatableResponse getProducts() {
        return SerenityRest.given()
                .when()
                .get(EndPoints.ALL_PRODUCTS)
                .then();

    }

    @Step
    public ValidatableResponse createProduct(String name, String type, int price, int shipping, String upc, String description, String manufacturer, String model, String url, String image) {
        ProductPojo productPojo = new ProductPojo();
        productPojo.setManufacturer(manufacturer);
        productPojo.setModel(model);
        productPojo.setUrl(url);
        productPojo.setName(name);
        productPojo.setType(type);
        productPojo.setPrice(price);
        productPojo.setDescription(description);
        productPojo.setImage(image);
        productPojo.setShipping(shipping);
        productPojo.setUpc(upc);

        return SerenityRest.given()
                .header("Content-Type", "application/json")
                .when()
                .body(productPojo)
                .post(EndPoints.ALL_PRODUCTS)
                .then();
    }

    @Step
    public ValidatableResponse getProductByID(int productID) {
        return SerenityRest.given()
                .pathParam("id", productID)
                .when()
                .get(EndPoints.ALL_PRODUCTS + EndPoints.GET_PRODUCT_BY_ID)
                .then();
    }

    @Step
    public ValidatableResponse updateProduct(String name, String type, int price, int shipping, String upc, String description, String manufacturer, String model, String url, String image,int productID) {
        ProductPojo productPojo = new ProductPojo();
        productPojo.setManufacturer(manufacturer);
        productPojo.setModel(model);
        productPojo.setUrl(url);
        productPojo.setName(name);
        productPojo.setType(type);
        productPojo.setPrice(price);
        productPojo.setDescription(description);
        productPojo.setImage(image);
        productPojo.setShipping(shipping);
        productPojo.setUpc(upc);

        return SerenityRest.given()
                .header("Content-Type", "application/json")
                .pathParam("id",productID)
                .when()
                .body(productPojo)
                .patch(EndPoints.ALL_PRODUCTS + EndPoints.UPDATE_PRODUCT_BY_ID)
                .then();
    }

    @Step
    public ValidatableResponse deleteProductByID(int productID) {
        return SerenityRest.given()
                .pathParam("id", productID)
                .when()
                .delete(EndPoints.ALL_PRODUCTS + EndPoints.DELETE_PRODUCT_BY_ID)
                .then();
    }
}

