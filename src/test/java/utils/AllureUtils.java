package utils;

import io.qameta.allure.Allure;
import io.restassured.response.Response;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

public class AllureUtils {

    public static void attachResponse(Response response, String name) {
        Allure.addAttachment(
                name,
                "application/json",
                new ByteArrayInputStream(response.asPrettyString().getBytes(StandardCharsets.UTF_8)),
                ".json"
        );
    }
}