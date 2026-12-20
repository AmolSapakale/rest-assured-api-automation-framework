package com.api.tests;

import com.api.constants.*;
import com.api.records.*;
import com.api.utilities.DateTimeUtil.*;
import com.api.utilities.SpecUtil;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import static com.api.utilities.DateTimeUtil.getPastTimeWithUserInputDays;
import static io.restassured.RestAssured.*;

public class CreateJobAPITest {

    @Test
    public void createJobAPITest() {

        System.out.println(Instant.now().minus(10, ChronoUnit.DAYS));


        Customer customer = new Customer("A", "B", "12345678", "", "test@test.com", "");
        CustomerAddress customer_address = new CustomerAddress("A123", "223", "Test Street", "Near BBC Bhavan", "HGB", "427472", "India", "Telangana");
        CustomerProduct customer_product = new CustomerProduct(getPastTimeWithUserInputDays(10), "12225928749009", "12225928749009", "12225928749009",getPastTimeWithUserInputDays(20), Product.NEXUS_2.getCode(), Model.GALAXY.getCode());
        Problems problems = new Problems(Problem.POOR_BATTERY_LIFE.getCode(), "Test Remark");
        List<Problems> problemList = new ArrayList<>();
        problemList.add(problems);


        CreateJob createJob = new CreateJob(Service_Location.SERVICE_LOCATION_A.getCode(), Platform.FRONT_DESK.getCode(), Warranty_Status.IN_WARRANTY.getCode(), OEM.GOOGlE.getCode(), customer, customer_address, customer_product, problemList);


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
