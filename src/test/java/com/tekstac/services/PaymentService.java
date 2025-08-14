package com.tekstac.services;

import com.tekstac.core.RestAssuredManager;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class PaymentService {

    private final String base;

    public PaymentService(String baseUrl) {
        this.base = baseUrl;
    }

    // GET /viewPaymentList
    public Response viewPaymentList(String token) {
        RequestSpecification spec = RestAssuredManager.buildSpecWithToken(base, token);
        return given().spec(spec).when().get("/viewPaymentList").then().extract().response();
    }

    // GET /viewPaymentById/{paymentId}
    public Response viewPaymentById(String token, int paymentId) {
        RequestSpecification spec = RestAssuredManager.buildSpecWithToken(base, token);
        return given().spec(spec).pathParam("paymentId", paymentId)
                .when().get("/viewPaymentById/{paymentId}").then().extract().response();
    }

    // GET /viewPaymentByMode?paymentMode=UPI
    public Response viewPaymentByMode(String token, String mode) {
        RequestSpecification spec = RestAssuredManager.buildSpecWithToken(base, token);
        return given().spec(spec).queryParam("paymentMode", mode)
                .when().get("/viewPaymentByMode").then().extract().response();
    }

    // POST /addPayment (Content-Type: application/x-www-form-urlencoded)
    public Response addPayment(String token, Map<String, ?> formParams) {
        RequestSpecification spec = RestAssuredManager.buildSpecWithToken(base, token);
        return given().spec(spec)
                .contentType(ContentType.URLENC)
                .formParams(formParams)
                .when().post("/addPayment").then().extract().response();
    }

    // PUT /updatePaymentAmount (form params: paymentId & paymentAmount)
    public Response updatePaymentAmount(String token, Map<String, ?> formParams) {
        RequestSpecification spec = RestAssuredManager.buildSpecWithToken(base, token);
        return given().spec(spec)
                .contentType(ContentType.URLENC)
                .formParams(formParams)
                .when().put("/updatePaymentAmount").then().extract().response();
    }

    // DELETE /deletePaymentById/{paymentId}
    public Response deletePaymentById(String token, int paymentId) {
        RequestSpecification spec = RestAssuredManager.buildSpecWithToken(base, token);
        return given().spec(spec).pathParam("paymentId", paymentId)
                .when().delete("/deletePaymentById/{paymentId}").then().extract().response();
    }
}
