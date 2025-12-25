package com.bestbuy.testsuite;

import com.bestbuy.UserInfo.ProductInfoSteps;
import com.bestbuy.constants.EndPoints;
import com.bestbuy.testbase.TestBase;
import com.bestbuy.utils.TestUtils;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit.runners.SerenityRunner;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.hamcrest.Matchers.equalTo;


@RunWith(SerenityRunner.class)
    public class ProductInfoCrud extends TestBase {

        @Steps
        ProductInfoSteps steps;
        static String name = TestUtils.getRandomValue() + "testuser";
        static String type = TestUtils.getRandomValue() + "test@test.com";
        static int price = Integer.parseInt(TestUtils.getRandomValue());
        static String upc = TestUtils.getRandomValue();
        static int shipping = 0;
        static String description = TestUtils.getRandomValue() + "description";
        static String manufacturer = TestUtils.getRandomValue() + "manufacturer";
        static String model = TestUtils.getRandomValue() + "model";
        static int productID;
        static String productName;


        @Test
        public void test001() {
            steps.getProducts().log().all().statusCode(200);
        }

        @Test
        public void test002() {
            ValidatableResponse response = steps.createProduct(name, type, price, shipping, upc, description, manufacturer, model, EndPoints.URL, EndPoints.IMAGE);
            response.log().all().statusCode(201);
            productID = response.extract().path("id");
            productName = response.extract().path("name");
        }

        @Test
        public void test003() {
            ValidatableResponse response = steps.getProductByID(productID);
            response.log().all().statusCode(200);
            response.body("name", equalTo(productName));
        }

        @Test
        public void test004() {
            name = name + "Updated";
            ValidatableResponse response = steps.updateProduct(name, type, price, shipping, upc, description, manufacturer, model, EndPoints.URL, EndPoints.IMAGE, productID);
            response.log().all().statusCode(200);
            response.body("name", equalTo(name));
        }

        @Test
        public void test005() {
            ValidatableResponse response = steps.deleteProductByID(productID);
            response.log().all().statusCode(200);
            steps.getProductByID(productID).statusCode(404);
        }
    }

