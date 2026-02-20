package clients;

import config.RestAssuredConfig;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.courier.CourierCreateRequest;
import models.courier.CourierLoginRequest;

import static constants.Endpoints.*;
import static io.restassured.RestAssured.given;

public class CourierApiClient {

    @Step("Создание нового курьера")
    public Response createCourier(CourierCreateRequest request) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .body(request)
                .post(COURIER)
                .thenReturn();
    }

    @Step("Авторизация курьера")
    public Response loginCourier(CourierLoginRequest request) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .body(request)
                .post(COURIER_LOGIN)
                .thenReturn();
    }

    @Step("Авторизация курьера по данным создания")
    public Response loginCourier(CourierCreateRequest createRequest) {
        return loginCourier(CourierLoginRequest.from(createRequest));
    }

    @Step("Удаление курьера с ID: {courierId}")
    public Response deleteCourier(Integer courierId) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .delete(COURIER + "/" + courierId)
                .thenReturn();
    }

    @Step("Получение ID курьера после авторизации")
    public Integer getCourierId(CourierCreateRequest request) {
        return loginCourier(request)
                .then()
                .statusCode(200)
                .extract()
                .path("id");
    }
}