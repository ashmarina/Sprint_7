package clients;

import config.RestAssuredConfig;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import models.order.OrderCreateRequest;

import java.util.Map;

import static constants.Endpoints.*;
import static io.restassured.RestAssured.given;

public class OrderApiClient {

    @Step("Создание нового заказа")
    public Response createOrder(OrderCreateRequest request) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .body(request)
                .post(ORDERS)
                .thenReturn();
    }

    @Step("Получение списка заказов")
    public Response getOrders() {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .get(ORDERS)
                .thenReturn();
    }

    @Step("Получение списка заказов с параметрами")
    public Response getOrders(Map<String, Object> queryParams) {
        if (queryParams == null || queryParams.isEmpty()) {
            return getOrders();
        }
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .queryParams(queryParams)
                .get(ORDERS)
                .thenReturn();
    }

    @Step("Принятие заказа с ID: {orderId} курьером с ID: {courierId}")
    public Response acceptOrder(Integer orderId, Integer courierId) {
        if (orderId == null || courierId == null) {
            // Для тестирования ошибок с null параметрами
            String url = ORDERS_ACCEPT.replace("/{id}", "");
            return given()
                    .spec(RestAssuredConfig.getBaseSpec())
                    .put(url)
                    .thenReturn();
        }
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .queryParam("courierId", courierId)
                .put(ORDERS_ACCEPT.replace("{id}", String.valueOf(orderId)))
                .thenReturn();
    }

    @Step("Получение заказа по трек-номеру: {trackId}")
    public Response getOrderByTrack(Integer trackId) {
        if (trackId == null) {
            return given()
                    .spec(RestAssuredConfig.getBaseSpec())
                    .get(ORDERS_TRACK)
                    .thenReturn();
        }
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .queryParam("t", trackId)
                .get(ORDERS_TRACK)
                .thenReturn();
    }

    @Step("Отмена заказа с трек-номером: {trackId}")
    public Response cancelOrder(Integer trackId) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .body(Map.of("track", trackId))
                .put(ORDERS_CANCEL)
                .thenReturn();
    }

    @Step("Завершение заказа с ID: {orderId}")
    public Response finishOrder(Integer orderId) {
        return given()
                .spec(RestAssuredConfig.getBaseSpec())
                .put(ORDERS_FINISH.replace("{id}", String.valueOf(orderId)))
                .thenReturn();
    }
}