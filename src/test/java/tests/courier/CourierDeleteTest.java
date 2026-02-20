package tests.courier;

import clients.CourierApiClient;
import constants.ErrorMessage;
import constants.TestFailMessage;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.courier.CourierCreateRequest;
import models.courier.CourierResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.DataGenerator;

import static constants.TestFailMessage.*;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Courier Management")
@Feature("Delete Courier")
@DisplayName("Тесты на удаление курьера")
public class CourierDeleteTest {
    private CourierApiClient courierClient;
    private CourierCreateRequest testCourier;
    private Integer createdCourierId;

    @BeforeEach
    void setUp() {
        courierClient = new CourierApiClient();
        testCourier = DataGenerator.generateUniqueCourier();

        Response createResponse = courierClient.createCourier(testCourier);
        assertEquals(201, createResponse.statusCode(), WRONG_STATUS_CODE_201);

        createdCourierId = courierClient.getCourierId(testCourier);
        assertNotNull(createdCourierId, ID_NULL);
    }

    @Test
    @Story("Успешное удаление курьера")
    @DisplayName("Удаление существующего курьера по ID")
    @Description("Проверка успешного удаления курьера и получения ok: true")
    void deleteCourierSuccess() {
        Response response = courierClient.deleteCourier(createdCourierId);

        assertEquals(200, response.statusCode(), WRONG_STATUS_CODE_200);

        CourierResponse courierResponse = response.as(CourierResponse.class);
        assertTrue(courierResponse.getOk(), OK_FALSE);

        Response loginResponse = courierClient.loginCourier(testCourier);
        assertEquals(404, loginResponse.statusCode(), WRONG_STATUS_CODE_404);

        createdCourierId = null;
    }

    @Test
    @Story("Ошибка при удалении")
    @DisplayName("Удаление курьера без указания ID")
    @Description("Проверка ошибки при удалении курьера без ID")
    void deleteCourierWithoutId() {
        Response response = courierClient.deleteCourier(null);

        assertEquals(400, response.statusCode(), WRONG_STATUS_CODE_400);

        CourierResponse errorResponse = response.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_DELETE_MISSING_ID, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_DELETE_MISSING_ID, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при удалении")
    @DisplayName("Удаление курьера с несуществующим ID")
    @Description("Проверка ошибки при удалении курьера с несуществующим ID")
    void deleteCourierWithWrongId() {
        int nonExistentId = 0;

        Response response = courierClient.deleteCourier(nonExistentId);

        assertEquals(404, response.statusCode(), WRONG_STATUS_CODE_404);

        CourierResponse errorResponse = response.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_DELETE_NOT_FOUND, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_DELETE_NOT_FOUND, errorResponse.getMessage()));
    }
}