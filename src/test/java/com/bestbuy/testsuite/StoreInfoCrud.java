package com.bestbuy.testsuite;

import com.bestbuy.UserInfo.StoreInfoSteps;
import com.bestbuy.constants.ConstantVariable;
import com.bestbuy.testbase.TestBase;
import com.bestbuy.utils.TestUtils;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit.runners.SerenityRunner;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.equalTo;


@RunWith(SerenityRunner.class)
    public class StoreInfoCrud extends TestBase {

        @Steps
        StoreInfoSteps steps;
        static String name = TestUtils.getRandomValue() + "testuser";
        static String type = TestUtils.getRandomValue() + "test@test.com";
        static double lat = Double.parseDouble(TestUtils.getRandomValue());
        static double lng = Double.parseDouble(TestUtils.getRandomValue());
        static String address = TestUtils.getRandomValue() + "address";
        static String address2 = TestUtils.getRandomValue() + "address2";
        static String city = TestUtils.getRandomValue() + "city";
        static String state = TestUtils.getRandomValue() + "state";
        static String zip = TestUtils.getRandomValue();
        static String hours = ConstantVariable.HOURSE;
        static Map<String, Object> services = new HashMap<>();
        static int storeID;
        static String storeName;


//    @Test
//    public void test001() {
//        steps.getStores().log().all().statusCode(200);
//    }

        @Test
        public void test002() {
            ValidatableResponse response = steps.createStore(name, type, lat, lng, address, address2, city, state, zip, hours);
            response.log().all().statusCode(201);
            storeID = response.extract().path("id");
            storeName = response.extract().path("name");
        }

        @Test
        public void test003() {
            ValidatableResponse response = steps.getStoreByID(storeID);
            response.log().all().statusCode(200);
            response.body("name", equalTo(storeName));
        }

        @Test
        public void test004() {
            name = name + "Updated";
            ValidatableResponse response = steps.updateStore(name, type, lat, lng, address, address2, city, state, zip, hours, storeID);
            response.log().all().statusCode(200);
            response.body("name", equalTo(name));
        }

        @Test
        public void test005() {
            ValidatableResponse response = steps.deleteStoreByID(storeID);
            response.log().all().statusCode(200);
            steps.getStoreByID(storeID).statusCode(404);
        }
    }

