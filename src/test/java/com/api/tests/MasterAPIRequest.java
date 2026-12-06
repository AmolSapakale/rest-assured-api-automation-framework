package com.api.tests;

import com.api.constants.LoginRoles;
import com.api.utilities.AuthTokenProvider;
import com.api.utilities.ConfigManager;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static com.api.utilities.AuthTokenProvider.*;
import static com.api.utilities.ConfigManager.*;
import static org.hamcrest.Matchers.*;

public class MasterAPIRequest {

    @Test
    public void masterAPITest() {

        given()
                .baseUri(getProperty("base_uri"))
                .header("Authorization", generateAuthToken(LoginRoles.ENGINEER))
                .header("Content-Type", "")
                .log().all()
                .when()
                .post("master")
                .then()
                .log().all()
                .statusCode(200)
                .time(Matchers.lessThan(1000L))
                .body("message", equalTo("Success"))
                .body("data", notNullValue())
                .body("data", hasKey("mst_oem"))
                .body("data.mst_oem.size()", equalTo(2))
                .body("data.mst_model.size()", greaterThan(0))
                .body("data.mst_oem.id", everyItem(notNullValue()))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/master-api-response-schema.json"));
    }

    @Test
    public void masterAPITestInvalidToken() {
        given()
                .baseUri(getProperty("base_uri"))
                .header("Authorization", "")
                .header("Content-Type", "")
                .log().all()
                .when()
                .post("master")
                .then()
                .log().all()
                .statusCode(401);


    }

}
