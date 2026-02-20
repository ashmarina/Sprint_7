package tests.order;

import clients.OrderApiClient;
import constants.TestFailMessage;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static constants.TestFailMessage.*;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Order Management")
@Feature("Get Orders List")
@DisplayName("Тесты на получение списка заказов")
public class OrderListTest {
    private OrderApiClient orderClient;

    @BeforeEach
    void setUp() {
        orderClient = new OrderApiClient();
    }

    @Test
    @Story("Получение списка заказов")
    @DisplayName("Получение всех заказов")
    @Description("Проверка, что в теле ответа возвращается список заказов")
    void getOrdersListReturnsOrders() {
        Response response = orderClient.getOrders();

        assertEquals(200, response.statusCode(), WRONG_STATUS_CODE_200);

        List<Object> orders = response.jsonPath().getList("orders");
        assertNotNull(orders, MISSING_FIELD);
        assertFalse(orders.isEmpty(), ORDERS_EMPTY);

        Object pageInfo = response.jsonPath().get("pageInfo");
        assertNotNull(pageInfo, MISSING_FIELD);

        List<Object> availableStations = response.jsonPath().getList("availableStations");
        assertNotNull(availableStations, MISSING_FIELD);
    }

    @Test
    @Story("Получение списка заказов с параметрами")
    @DisplayName("Получение заказов с лимитом")
    @Description("Проверка получения заказов с параметром limit")
    void getOrdersWithLimit() {
        java.util.HashMap<String, Object> params = new java.util.HashMap<>();
        params.put("limit", 5);

        Response response = orderClient.getOrders(params);

        assertEquals(200, response.statusCode(), WRONG_STATUS_CODE_200);

        Integer limit = response.jsonPath().get("pageInfo.limit");
        assertEquals(5, limit, wrongField("limit", 5, limit));

        List<Object> orders = response.jsonPath().getList("orders");
        assertTrue(orders.size() <= 5,
                wrongField("orders size", "<=5", orders.size()));
    }

    @Test
    @Story("Проверка структуры ответа")
    @DisplayName("Проверка всех полей первого заказа")
    @Description("Проверка, что первый заказ содержит все необходимые поля")
    void verifyFirstOrderFields() {
        Response response = orderClient.getOrders();

        assertEquals(200, response.statusCode(), WRONG_STATUS_CODE_200);

        Integer id = response.jsonPath().get("orders[0].id");
        String firstName = response.jsonPath().get("orders[0].firstName");
        Integer track = response.jsonPath().get("orders[0].track");
        String createdAt = response.jsonPath().get("orders[0].createdAt");

        assertNotNull(id, MISSING_FIELD);
        assertNotNull(firstName, MISSING_FIELD);
        assertNotNull(track, MISSING_FIELD);
        assertNotNull(createdAt, MISSING_FIELD);
    }
}