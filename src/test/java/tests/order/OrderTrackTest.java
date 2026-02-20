package tests.order;

import clients.OrderApiClient;
import constants.ErrorMessage;
import constants.TestFailMessage;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.order.OrderCreateRequest;
import models.order.OrderResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.DataGenerator;

import static constants.TestFailMessage.*;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Order Management")
@Feature("Get Order by Track")
@DisplayName("Тесты на получение заказа по трек-номеру")
public class OrderTrackTest {
    private OrderApiClient orderClient;
    private Integer createdOrderTrack;

    @BeforeEach
    void setUp() {
        orderClient = new OrderApiClient();

        OrderCreateRequest orderRequest = DataGenerator.generateOrder();
        Response createResponse = orderClient.createOrder(orderRequest);
        assertEquals(201, createResponse.statusCode(), WRONG_STATUS_CODE_201);

        createdOrderTrack = createResponse.as(OrderResponse.class).getTrack();
        assertNotNull(createdOrderTrack, TRACK_NULL);
    }

    @Test
    @Story("Успешное получение заказа")
    @DisplayName("Получение заказа по существующему трек-номеру")
    @Description("Проверка успешного получения заказа по валидному трек-номеру")
    void getOrderByTrackSuccess() {
        Response response = orderClient.getOrderByTrack(createdOrderTrack);

        assertEquals(200, response.statusCode(), WRONG_STATUS_CODE_200);

        assertNotNull(response.jsonPath().get("order"), MISSING_FIELD);

        Integer track = response.jsonPath().getInt("order.track");
        assertEquals(createdOrderTrack, track,
                wrongField("track", createdOrderTrack, track));

        assertNotNull(response.jsonPath().get("order.firstName"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.lastName"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.address"), MISSING_FIELD);
    }

    @Test
    @Story("Ошибка при получении заказа")
    @DisplayName("Получение заказа без указания трек-номера")
    @Description("Проверка ошибки при запросе заказа без трек-номера")
    void getOrderByTrackWithoutTrack() {
        Response response = orderClient.getOrderByTrack(null);

        assertEquals(400, response.statusCode(), WRONG_STATUS_CODE_400);

        String message = response.jsonPath().getString("message");
        assertEquals(ErrorMessage.ORDER_TRACK_MISSING_ID, message,
                wrongMessage(ErrorMessage.ORDER_TRACK_MISSING_ID, message));
    }

    @Test
    @Story("Ошибка при получении заказа")
    @DisplayName("Получение заказа с несуществующим трек-номером")
    @Description("Проверка ошибки при запросе заказа с несуществующим трек-номером")
    void getOrderByTrackWithWrongTrack() {
        int nonExistentTrack = 999999;

        Response response = orderClient.getOrderByTrack(nonExistentTrack);

        assertEquals(404, response.statusCode(), WRONG_STATUS_CODE_404);

        String message = response.jsonPath().getString("message");
        assertEquals(ErrorMessage.ORDER_TRACK_NOT_FOUND, message,
                wrongMessage(ErrorMessage.ORDER_TRACK_NOT_FOUND, message));
    }

    @Test
    @Story("Проверка полей заказа")
    @DisplayName("Проверка всех полей полученного заказа")
    @Description("Проверка, что полученный заказ содержит все необходимые поля")
    void verifyAllOrderFields() {
        Response response = orderClient.getOrderByTrack(createdOrderTrack);

        assertEquals(200, response.statusCode(), WRONG_STATUS_CODE_200);

        assertNotNull(response.jsonPath().get("order.id"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.firstName"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.lastName"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.address"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.metroStation"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.phone"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.rentTime"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.deliveryDate"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.track"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.status"), MISSING_FIELD);
        assertNotNull(response.jsonPath().get("order.createdAt"), MISSING_FIELD);
    }
}