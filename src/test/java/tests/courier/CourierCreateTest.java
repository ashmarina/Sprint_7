package tests.courier;

import clients.CourierApiClient;
import constants.ErrorMessage;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.courier.CourierCreateRequest;
import models.courier.CourierResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.DataGenerator;

import static constants.TestFailMessage.*;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Courier Management")
@Feature("Create Courier")
@DisplayName("Тесты на создание курьера")
public class CourierCreateTest {
    private CourierApiClient courierClient;
    private CourierCreateRequest testCourier;
    private Integer createdCourierId;

    @BeforeEach
    void setUp() {
        courierClient = new CourierApiClient();
        testCourier = DataGenerator.generateUniqueCourier();
    }

    @AfterEach
    void cleanUp() {
        if (createdCourierId != null) {
            courierClient.deleteCourier(createdCourierId);
        }
    }

    @Test
    @Story("Успешное создание курьера")
    @DisplayName("Создание курьера с валидными данными")
    @Description("Проверка успешного создания курьера и получения ok: true")
    void createCourierSuccess() {
        Response response = courierClient.createCourier(testCourier);

        assertEquals(201, response.statusCode(), WRONG_STATUS_CODE_201);

        CourierResponse courierResponse = response.as(CourierResponse.class);
        assertTrue(courierResponse.getOk(), OK_FALSE);

        createdCourierId = courierClient.getCourierId(testCourier);
        assertNotNull(createdCourierId, ID_NULL);
    }

    @Test
    @Story("Ошибка при создании дубликата")
    @DisplayName("Создание курьера с существующим логином")
    @Description("Проверка, что нельзя создать двух курьеров с одинаковым логином")
    void createDuplicateCourier() {
        Response firstResponse = courierClient.createCourier(testCourier);
        assertEquals(201, firstResponse.statusCode(), WRONG_STATUS_CODE_201);

        createdCourierId = courierClient.getCourierId(testCourier);

        Response duplicateResponse = courierClient.createCourier(testCourier);
        assertEquals(409, duplicateResponse.statusCode(), WRONG_STATUS_CODE_409);

        CourierResponse errorResponse = duplicateResponse.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_CREATE_DUPLICATE, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_CREATE_DUPLICATE, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при отсутствии обязательных полей")
    @DisplayName("Создание курьера без логина")
    @Description("Проверка ошибки при создании курьера без логина")
    void createCourierWithoutLogin() {
        CourierCreateRequest invalidCourier = CourierCreateRequest.builder()
                .password("password")
                .firstName("Name")
                .build();

        Response response = courierClient.createCourier(invalidCourier);

        assertEquals(400, response.statusCode(), WRONG_STATUS_CODE_400);

        CourierResponse errorResponse = response.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_CREATE_MISSING_FIELD, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_CREATE_MISSING_FIELD, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при отсутствии обязательных полей")
    @DisplayName("Создание курьера без пароля")
    @Description("Проверка ошибки при создании курьера без пароля")
    void createCourierWithoutPassword() {
        CourierCreateRequest invalidCourier = CourierCreateRequest.builder()
                .login("login_" + System.currentTimeMillis())
                .firstName("Name")
                .build();

        Response response = courierClient.createCourier(invalidCourier);

        assertEquals(400, response.statusCode(), WRONG_STATUS_CODE_400);

        CourierResponse errorResponse = response.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_CREATE_MISSING_FIELD, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_CREATE_MISSING_FIELD, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при отсутствии обязательных полей")
    @DisplayName("Создание курьера без логина и пароля")
    @Description("Проверка ошибки при создании курьера без логина и пароля")
    void createCourierWithoutLoginAndPassword() {
        CourierCreateRequest invalidCourier = CourierCreateRequest.builder()
                .firstName("Name")
                .build();

        Response response = courierClient.createCourier(invalidCourier);

        assertEquals(400, response.statusCode(), WRONG_STATUS_CODE_400);

        CourierResponse errorResponse = response.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_CREATE_MISSING_FIELD, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_CREATE_MISSING_FIELD, errorResponse.getMessage()));
    }
}