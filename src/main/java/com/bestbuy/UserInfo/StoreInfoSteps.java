package com.bestbuy.UserInfo;

import com.bestbuy.constants.EndPoints;
import com.bestbuy.model.StorePojo;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;

public class StoreInfoSteps {
    @Step
    public ValidatableResponse getStores() {
        return SerenityRest.given()
                .when()
                .get(EndPoints.ALL_STORES)
                .then();

    }

    @Step
    public ValidatableResponse createStore(String name,
                                           String type,
                                           double lat,
                                           double lng,
                                           String address,
                                           String address2,
                                           String city,
                                           String state,
                                           String zip,
                                           String hours
    ) {
        StorePojo storePojo = new StorePojo();
        storePojo.setName(name);
        storePojo.setAddress(address);
        storePojo.setCity(city);
        storePojo.setType(type);
        storePojo.setLat(lat);
        storePojo.setHours(hours);
        storePojo.setLng(lng);
        storePojo.setZip(zip);
        storePojo.setState(state);
        storePojo.setAddress2(address2);


        return SerenityRest.given()
                .header("Content-Type", "application/json")
                .when()
                .body(storePojo)
                .post(EndPoints.ALL_STORES)
                .then();
    }

    @Step
    public ValidatableResponse getStoreByID(int productID) {
        return SerenityRest.given()
                .pathParam("id", productID)
                .when()
                .get(EndPoints.ALL_STORES + EndPoints.GET_STORE_BY_ID)
                .then();
    }

    @Step
    public ValidatableResponse updateStore(String name,
                                           String type,
                                           double lat,
                                           double lng,
                                           String address,
                                           String address2,
                                           String city,
                                           String state,
                                           String zip,
                                           String hours,int storeID) {
        StorePojo storePojo = new StorePojo();
        storePojo.setName(name);
        storePojo.setAddress(address);
        storePojo.setCity(city);
        storePojo.setType(type);
        storePojo.setLat(lat);
        storePojo.setHours(hours);
        storePojo.setLng(lng);
        storePojo.setZip(zip);
        storePojo.setState(state);
        storePojo.setAddress2(address2);

        return SerenityRest.given()
                .header("Content-Type", "application/json")
                .pathParam("id",storeID)
                .when()
                .body(storePojo)
                .patch(EndPoints.ALL_STORES + EndPoints.UPDATE_STORE_BY_ID)
                .then();
    }

    @Step
    public ValidatableResponse deleteStoreByID(int storeID) {
        return SerenityRest.given()
                .pathParam("id", storeID)
                .when()
                .delete(EndPoints.ALL_STORES + EndPoints.DELETE_STORE_BY_ID)
                .then();
    }
}

