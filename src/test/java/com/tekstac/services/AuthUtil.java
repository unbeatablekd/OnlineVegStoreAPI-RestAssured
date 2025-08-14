package com.tekstac.services;

import com.tekstac.config.ConfigReader;
import com.tekstac.core.RestAssuredManager;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class AuthUtil {

    public static String getAccessToken() {
        String base = ConfigReader.get("auth.baseUrl");
        String loginPath = ConfigReader.get("auth.loginPath");
        String tokenPath = ConfigReader.get("auth.tokenPath");
        String username = ConfigReader.get("auth.username");
        String password = ConfigReader.get("auth.password");

        RequestSpecification spec = RestAssuredManager.buildSpec(base);

        // Step 1: Login to get auth_code
        Map<String, String> loginParams = new HashMap<>();
        loginParams.put("username", username);
        loginParams.put("password", password);

        Response loginResp = given()
                .spec(spec)
                .contentType("application/x-www-form-urlencoded")
                .formParams(loginParams)
                .when()
                .post(loginPath)
                .then()
                .statusCode(200)
                .log().all()
                .extract()
                .response();

        String authCode = loginResp.jsonPath().getString("auth_code"); // exact key from API
        if (authCode == null || authCode.isEmpty()) {
            throw new RuntimeException("Login failed, no auth_code returned: " + loginResp.asString());
        }

        // Step 2: Get token using auth_code
        Map<String, String> tokenParams = new HashMap<>();
        tokenParams.put("auth_code", authCode); // exact key name required by API

        Response tokenResp = given()
                .spec(spec)
                .contentType("application/x-www-form-urlencoded")
                .formParams(tokenParams)
                .when()
                .post(tokenPath)
                .then()
                .statusCode(200)
                .log().all()
                .extract()
                .response();

        String token = tokenResp.jsonPath().getString("access_token");
        if (token == null || token.isEmpty()) {
            throw new RuntimeException("Token request failed, no access_token returned: " + tokenResp.asString());
        }

        return token;
    }
}
