package com.api.utilities;

import com.api.constants.LoginRoles;
import com.api.pojo.UserCredentials;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.hamcrest.Matchers;

import javax.management.relation.Role;

import static com.api.utilities.ConfigManager.*;

public class SpecUtil {


    public static RequestSpecification requestSpec() {
        //Takes care of common request sections for GET, DELETE
        RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getProperty("base_uri"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.URI)
                .log(LogDetail.METHOD)
                .log(LogDetail.HEADERS)
                .log(LogDetail.BODY)
                .build();

        return requestSpecification;


    }


    public static RequestSpecification requestSpec(Object payload) {
        //Takes care of common request sections for POST, PATCH, PUT since they require a payload
        RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getProperty("base_uri"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .setBody(payload)
                .log(LogDetail.URI)
                .log(LogDetail.METHOD)
                .log(LogDetail.HEADERS)
                .log(LogDetail.BODY)
                .build();

        return requestSpecification;


    }

    public static RequestSpecification requestSpecWithAuth(LoginRoles role) {
        //Takes care of common request sections for POST, PATCH, PUT since they require a payload
        RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getProperty("base_uri"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("Authorization", AuthTokenProvider.generateAuthToken(role))
                .log(LogDetail.URI)
                .log(LogDetail.METHOD)
                .log(LogDetail.HEADERS)
                .log(LogDetail.BODY)
                .build();

        return requestSpecification;


    }


    public static RequestSpecification requestSpecWithAuthAndPayload(LoginRoles role, Object payload) {
        //Takes care of common request sections for POST, PATCH, PUT since they require a payload
        RequestSpecification requestSpecification = new RequestSpecBuilder()
                .setBaseUri(getProperty("base_uri"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .setBody(payload)
                .addHeader("Authorization", AuthTokenProvider.generateAuthToken(role))
                .log(LogDetail.URI)
                .log(LogDetail.METHOD)
                .log(LogDetail.HEADERS)
                .log(LogDetail.BODY)
                .build();

        return requestSpecification;
    }


    public static ResponseSpecification responseSpec(int statusCode) {
        ResponseSpecification responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(statusCode)
                .expectResponseTime(Matchers.lessThan(1000L))
                .log(LogDetail.ALL)
                .build();

        return responseSpecification;
    }

}
