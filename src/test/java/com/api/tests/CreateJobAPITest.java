package com.api.tests;

import com.api.constants.LoginRoles;
import com.api.pojo.*;
import com.api.utilities.AuthTokenProvider;
import com.api.utilities.ConfigManager;
import com.api.utilities.SpecUtil;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.*;

public class CreateJobAPITest {

    @Test
    public void createJobAPITest() {

        Customer customer = new Customer("A", "B", "12345678", "", "test@test.com", "");
        CustomerAddress customer_address = new CustomerAddress("A123", "223", "Test Street", "Near BBC Bhavan", "HGB", "427472", "India", "Telangana");
        CustomerProduct customer_product = new CustomerProduct("2025-04-06T18:30:00.000Z", "12225928749006", "12225928749006", "12225928749006", "2025-04-06T18:30:00.000Z", 1, 1);
        Problems problems = new Problems(12, "Test Product");
        List<Problems> problemList = new ArrayList<>();
        problemList.add(problems);


        CreateJob createJob = new CreateJob(0, 2, 1, 1, customer, customer_address, customer_product, problemList);


        given()
                .spec(SpecUtil.requestSpecWithAuthAndPayload(LoginRoles.FRONT_DESK, createJob))

                .when()
                .post("job/create")
                .then()
                .log().all()
                .statusCode(200)
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/create-job-api-response-schema.json"))
                .body("message", Matchers.equalTo("Job created successfully. "))
                .body("data.mst_service_location_id", Matchers.equalTo(1))
                .body("data.job_number", Matchers.startsWith("JOB_"));


    }
}
