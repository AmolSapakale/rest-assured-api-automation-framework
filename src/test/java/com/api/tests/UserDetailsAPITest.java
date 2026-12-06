package com.api.tests;

import com.api.constants.LoginRoles;
import com.api.utilities.ConfigManager;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static com.api.utilities.AuthTokenProvider.*;

public class UserDetailsAPITest {


    @Test
    public static void getUserDetails() {

        Response response = given()
                                .baseUri(ConfigManager.getProperty("base_uri"))
                                .header("Authorization", generateAuthToken(LoginRoles.QUALITY_CHECK))
                                .log().all()
                            .when()
                                .get("userdetails")
                            .then()
                                .log().all()
                                .statusCode(200)
                                .extract().response();

    }

}
