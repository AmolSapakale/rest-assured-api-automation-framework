package com.api.tests;

import com.api.constants.LoginRoles;
import com.api.utilities.AuthTokenProvider;
import com.api.utilities.ConfigManager;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class CountAPITest {

    @Test
    public void verifyCountAPIResponse() {

        given()
                .baseUri(ConfigManager.getProperty("base_uri"))
                .header("Authorization", AuthTokenProvider.generateAuthToken(LoginRoles.FRONT_DESK))
                .log().uri()
                .log().method()
                .log().headers()
                .when()
                .get("/dashboard/count")
                .then()
                .log().all()
                .statusCode(200)
                .body("message", Matchers.equalTo("Success"))
                .time(Matchers.lessThan(1500L))
                .body("data", Matchers.notNullValue())
                .body("data.size()", Matchers.equalTo(3))
                .body("data.count", Matchers.everyItem(Matchers.greaterThanOrEqualTo(0)))
                .body("data.label", Matchers.everyItem(Matchers.not(Matchers.blankOrNullString())))
                .body("data.key",Matchers.containsInAnyOrder("pending_for_delivery","created_today","pending_fst_assignment"))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/count-api-response-schema.json"));


    }

    @Test
    public void verifyCountAPIResponse_MissingAuthToken(){
        given()
                .baseUri(ConfigManager.getProperty("base_uri"))
                //.header("Authorization", AuthTokenProvider.generateAuthToken(LoginRoles.FRONT_DESK))
                .log().uri()
                .log().method()
                .log().headers()
                .when()
                .get("/dashboard/count")
                .then()
                .log().all()
                .statusCode(401);
    }


}
