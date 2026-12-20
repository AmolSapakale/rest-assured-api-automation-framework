package com.api.tests;

import com.api.records.UserCredentials;
import com.api.utilities.SpecUtil;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class LoginAPITest {

    @Test
    public static void postTest(){



        UserCredentials uc = new UserCredentials(
                "iamfd",
                "password"
        );
        Response response =  given()
                                    .spec(SpecUtil.requestSpec(uc))
                            .when()
                                    .post("login")
                             .then()
                                    .spec(SpecUtil.responseSpec(200))
                                    .body("message",Matchers.equalTo("Success"))
                                    .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/post-response-schema.json"))
                                    .extract().response();

        System.out.println(response.asPrettyString());
        System.out.println(response.jsonPath().getString("bookingid"));
    }



}
