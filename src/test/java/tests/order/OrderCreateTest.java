package tests.order;

import clients.OrderApiClient;
import constants.Color;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.order.OrderCreateRequest;
import models.order.OrderResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static constants.TestFailMessage.*;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Order Management")
@Feature("Create Order")
@DisplayName("Тесты на создание заказа")
public class OrderCreateTest {
    private OrderApiClient orderClient;

    @BeforeEach
    void setUp() {
        orderClient = new OrderApiClient();
    }

    private static Stream<Arguments> provideColorVariants() {
        return Stream.of(
                Arguments.of(List.of(Color.BLACK), "Только чёрный цвет"),
                Arguments.of(List.of(Color.GREY), "Только серый цвет"),
                Arguments.of(List.of(Color.BLACK, Color.GREY), "Оба цвета"),
                Arguments.of(List.of(), "Без указания цвета")
        );
    }

    @ParameterizedTest(name = "Создание заказа: {1}")
    @MethodSource("provideColorVariants")
    @Story("Создание заказа с разными цветами")
    @DisplayName("Параметризованный тест создания заказа")
    @Description("Проверка создания заказа с разными комбинациями цветов")
    void createOrderWithDifferentColors(List<Color> colors, String testName) {
        OrderCreateRequest orderRequest = OrderCreateRequest.createDefault().withColors(colors);

        Response response = orderClient.createOrder(orderRequest);

        assertEquals(201, response.statusCode(), WRONG_STATUS_CODE_201);

        OrderResponse orderResponse = response.as(OrderResponse.class);
        assertNotNull(orderResponse.getTrack(), TRACK_NULL);
        assertTrue(orderResponse.getTrack() > 0,
                wrongField("track", ">0", orderResponse.getTrack()));
    }
}