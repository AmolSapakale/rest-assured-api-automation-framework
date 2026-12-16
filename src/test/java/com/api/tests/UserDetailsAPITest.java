package com.api.tests;

import static com.api.constants.LoginRoles.*;

import com.api.utilities.ConfigManager;
import com.api.utilities.SpecUtil;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static com.api.utilities.AuthTokenProvider.*;

public class UserDetailsAPITest {


    @Test
    public static void getUserDetails() {

        Response response = given()
                .spec(SpecUtil.requestSpecWithAuth(QUALITY_CHECK))
                .when()
                .get("userdetails")
                .then()
                .spec(SpecUtil.responseSpec(200))
                .extract().response();

    }

}
