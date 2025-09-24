package com.api.base;

import com.api.utils.EnvironmentConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class BaseRequest {

    public static RequestSpecification getRequestSpec() {
        String token = EnvironmentConfig.getProperty("token");
        String baseURI = EnvironmentConfig.getProperty("baseURI");

        return new RequestSpecBuilder()
                .setBaseUri(baseURI)
                .addHeader("Authorization", "Bearer " + token)
                .addHeader("Content-Type", "application/json")
                .build();
    }
}
