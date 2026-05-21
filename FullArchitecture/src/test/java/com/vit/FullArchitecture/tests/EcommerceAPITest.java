package com.vit.FullArchitecture.tests;


import org.testng.annotations.Test;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class EcommerceAPITest {
    
    public static String firstName;
    public static String lastname;
    public static String postalCode;

    @Test(groups="api")
    public void GetRequestUser1() {

        Response res = given()
            .header("Content-Type","application/json")
        .when()
            .get("https://dummyjson.com/users/1")
        .then()
            .statusCode(200)
            .extract()
            .response();

        firstName =
                res.jsonPath()
                .getString("firstName");

        lastname =
                res.jsonPath()
                .getString("lastName");

        postalCode =
                res.jsonPath()
                .getString("address.postalCode");
    }
    }


