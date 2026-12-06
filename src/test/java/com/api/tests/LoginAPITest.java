package com.api.tests;

import com.api.pojo.UserCredentials;
import com.api.utilities.AuthTokenProvider;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static com.api.utilities.ConfigManager.*;

public class LoginAPITest {

    @Test
    public static void postTest(){



        UserCredentials uc = new UserCredentials(
                "iamfd",
                "password"
        );
        Response response =  given()
                                .baseUri(getProperty("base_uri"))
                                .header("Content-Type", ContentType.JSON)
                                .body(uc)
                                .log().uri()
                                .log().headers()
                                .log().method()
                                .log().body()
                            .when()
                                .post("login")
                             .then()
                                .log().all()
                                .statusCode(200)
                .time(Matchers.lessThan(2000L))
                .body("message",Matchers.equalTo("Success"))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/post-response-schema.json"))
                                .extract().response();

        System.out.println(response.asPrettyString());
        System.out.println(response.jsonPath().getString("bookingid"));
    }



}
