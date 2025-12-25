package com.bestbuy.testbase;

import io.restassured.RestAssured;
import org.junit.BeforeClass;

    /**
     * Created by Jay
     */
    public class TestBase {

        @BeforeClass
        public static void setUp() {
            RestAssured.baseURI="http://localhost";
            RestAssured.port=8081;
        }
    }

