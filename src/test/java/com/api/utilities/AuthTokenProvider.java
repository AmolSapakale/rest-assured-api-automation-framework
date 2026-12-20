package com.api.utilities;

import com.api.constants.LoginRoles;
import com.api.records.UserCredentials;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import static io.restassured.RestAssured.*;
public class AuthTokenProvider {

    private AuthTokenProvider(){}

    public static String generateAuthToken(LoginRoles loginRole) {


        UserCredentials uc = switch (loginRole){
            case FRONT_DESK -> new UserCredentials("iamfd","password");
            case SUPERVISOR -> new UserCredentials("iamsup","password");
            case ENGINEER -> new UserCredentials("iameng","password");
            case QUALITY_CHECK -> new UserCredentials("iamqc","password");
        };

        Response response = given()
                .baseUri(ConfigManager.getProperty("base_uri"))
                .header("Content-Type", ContentType.JSON)
                .body(uc)
                .when()
                .post("login")
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .body("message", Matchers.equalTo("Success"))
                .extract().response();

        String token = response.jsonPath().getString("data.token");
        return token;


    }


}
