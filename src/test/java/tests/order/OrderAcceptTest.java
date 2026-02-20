package tests.order;

import clients.CourierApiClient;
import clients.OrderApiClient;
import constants.ErrorMessage;
import constants.TestFailMessage;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.courier.CourierCreateRequest;
import models.order.OrderCreateRequest;
import models.order.OrderResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.DataGenerator;

import static constants.TestFailMessage.*;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Order Management")
@Feature("Accept Order")
@DisplayName("Тесты на принятие заказа курьером")
public class OrderAcceptTest {
    private CourierApiClient courierClient;
    private OrderApiClient orderClient;
    private CourierCreateRequest testCourier;
    private Integer courierId;
    private Integer orderId;
    private Integer orderTrack;

    @BeforeEach
    void setUp() {
        courierClient = new CourierApiClient();
        orderClient = new OrderApiClient();

        testCourier = DataGenerator.generateUniqueCourier();
        Response createCourierResponse = courierClient.createCourier(testCourier);
        assertEquals(201, createCourierResponse.statusCode(), WRONG_STATUS_CODE_201);

        courierId = courierClient.getCourierId(testCourier);
        assertNotNull(courierId, ID_NULL);

        OrderCreateRequest orderRequest = DataGenerator.generateOrder();
        Response orderResponse = orderClient.createOrder(orderRequest);
        assertEquals(201, orderResponse.statusCode(), WRONG_STATUS_CODE_201);

        orderTrack = orderResponse.as(OrderResponse.class).getTrack();
        assertNotNull(orderTrack, TRACK_NULL);

        Response trackResponse = orderClient.getOrderByTrack(orderTrack);
        assertEquals(200, trackResponse.statusCode(), WRONG_STATUS_CODE_200);

        orderId = trackResponse.jsonPath().getInt("order.id");
        assertNotNull(orderId, ID_NULL);
    }

    @AfterEach
    void cleanUp() {
        if (courierId != null) {
            courierClient.deleteCourier(courierId);
        }
    }

    @Test
    @Story("Успешное принятие заказа")
    @DisplayName("Принятие заказа существующим курьером")
    @Description("Проверка успешного принятия заказа с валидными ID заказа и курьера")
    void acceptOrderSuccess() {
        Response response = orderClient.acceptOrder(orderId, courierId);

        assertEquals(200, response.statusCode(), WRONG_STATUS_CODE_200);

        OrderResponse orderResponse = response.as(OrderResponse.class);
        assertTrue(orderResponse.getOk(), OK_FALSE);
    }

    @Test
    @Story("Ошибка при принятии заказа")
    @DisplayName("Принятие заказа без указания ID заказа")
    @Description("Проверка ошибки при принятии заказа без ID заказа")
    void acceptOrderWithoutOrderId() {
        Response response = orderClient.acceptOrder(null, courierId);

        assertEquals(400, response.statusCode(), WRONG_STATUS_CODE_400);

        OrderResponse errorResponse = response.as(OrderResponse.class);
        assertEquals(ErrorMessage.ORDER_ACCEPT_MISSING_ID, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.ORDER_ACCEPT_MISSING_ID, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при принятии заказа")
    @DisplayName("Принятие заказа без указания ID курьера")
    @Description("Проверка ошибки при принятии заказа без ID курьера")
    void acceptOrderWithoutCourierId() {
        Response response = orderClient.acceptOrder(orderId, null);

        assertEquals(400, response.statusCode(), WRONG_STATUS_CODE_400);

        OrderResponse errorResponse = response.as(OrderResponse.class);
        assertEquals(ErrorMessage.ORDER_ACCEPT_MISSING_ID, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.ORDER_ACCEPT_MISSING_ID, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при принятии заказа")
    @DisplayName("Принятие заказа с несуществующим ID заказа")
    @Description("Проверка ошибки при принятии заказа с несуществующим ID")
    void acceptOrderWithWrongOrderId() {
        int nonExistentOrderId = 999999;

        Response response = orderClient.acceptOrder(nonExistentOrderId, courierId);

        assertEquals(404, response.statusCode(), WRONG_STATUS_CODE_404);

        OrderResponse errorResponse = response.as(OrderResponse.class);
        assertEquals(ErrorMessage.ORDER_ACCEPT_ORDER_NOT_FOUND, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.ORDER_ACCEPT_ORDER_NOT_FOUND, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при принятии заказа")
    @DisplayName("Принятие заказа с несуществующим ID курьера")
    @Description("Проверка ошибки при принятии заказа с несуществующим ID курьера")
    void acceptOrderWithWrongCourierId() {
        int nonExistentCourierId = 999999;

        Response response = orderClient.acceptOrder(orderId, nonExistentCourierId);

        assertEquals(404, response.statusCode(), WRONG_STATUS_CODE_404);

        OrderResponse errorResponse = response.as(OrderResponse.class);
        assertEquals(ErrorMessage.ORDER_ACCEPT_COURIER_NOT_FOUND, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.ORDER_ACCEPT_COURIER_NOT_FOUND, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при повторном принятии")
    @DisplayName("Повторное принятие уже принятого заказа")
    @Description("Проверка ошибки при попытке принять заказ, который уже в работе")
    void acceptAlreadyAcceptedOrder() {
        Response firstAccept = orderClient.acceptOrder(orderId, courierId);
        assertEquals(200, firstAccept.statusCode(), WRONG_STATUS_CODE_200);

        Response secondAccept = orderClient.acceptOrder(orderId, courierId);

        assertEquals(409, secondAccept.statusCode(), WRONG_STATUS_CODE_409);

        OrderResponse errorResponse = secondAccept.as(OrderResponse.class);
        assertEquals(ErrorMessage.ORDER_ACCEPT_ALREADY_IN_PROGRESS, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.ORDER_ACCEPT_ALREADY_IN_PROGRESS, errorResponse.getMessage()));
    }
}