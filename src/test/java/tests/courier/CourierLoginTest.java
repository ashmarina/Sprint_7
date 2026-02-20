package tests.courier;

import clients.CourierApiClient;
import constants.ErrorMessage;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.courier.CourierCreateRequest;
import models.courier.CourierLoginRequest;
import models.courier.CourierResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.DataGenerator;

import static constants.TestFailMessage.*;
import static org.junit.jupiter.api.Assertions.*;

@Epic("Courier Management")
@Feature("Login Courier")
@DisplayName("Тесты на авторизацию курьера")
public class CourierLoginTest {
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
    }

    @AfterEach
    void cleanUp() {
        if (createdCourierId != null) {
            courierClient.deleteCourier(createdCourierId);
        }
    }

    @Test
    @Story("Успешная авторизация")
    @DisplayName("Авторизация с валидными данными")
    @Description("Проверка успешной авторизации и получения ID")
    void loginSuccess() {
        CourierLoginRequest loginRequest = CourierLoginRequest.builder()
                .login(testCourier.getLogin())
                .password(testCourier.getPassword())
                .build();

        Response response = courierClient.loginCourier(loginRequest);

        assertEquals(200, response.statusCode(), WRONG_STATUS_CODE_200);

        CourierResponse courierResponse = response.as(CourierResponse.class);
        assertNotNull(courierResponse.getId(), ID_NULL);
        assertEquals(createdCourierId, courierResponse.getId(),
                wrongField("id", createdCourierId, courierResponse.getId()));
    }

    @Test
    @Story("Ошибка при отсутствии полей")
    @DisplayName("Авторизация без логина")
    @Description("Проверка ошибки при авторизации без логина")
    void loginWithoutLogin() {
        CourierLoginRequest invalidRequest = CourierLoginRequest.builder()
                .password(testCourier.getPassword())
                .build();

        Response response = courierClient.loginCourier(invalidRequest);

        assertEquals(400, response.statusCode(), WRONG_STATUS_CODE_400);

        CourierResponse errorResponse = response.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_LOGIN_MISSING_FIELD, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_LOGIN_MISSING_FIELD, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при отсутствии полей")
    @DisplayName("Авторизация без пароля")
    @Description("Проверка ошибки при авторизации без пароля")
    void loginWithoutPassword() {
        CourierLoginRequest invalidRequest = CourierLoginRequest.builder()
                .login(testCourier.getLogin())
                .build();

        Response response = courierClient.loginCourier(invalidRequest);

        assertEquals(400, response.statusCode(), WRONG_STATUS_CODE_400);

        CourierResponse errorResponse = response.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_LOGIN_MISSING_FIELD, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_LOGIN_MISSING_FIELD, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при отсутствии полей")
    @DisplayName("Авторизация без логина и пароля")
    @Description("Проверка ошибки при авторизации без логина и пароля")
    void loginWithoutLoginAndPassword() {
        CourierLoginRequest invalidRequest = CourierLoginRequest.builder().build();

        Response response = courierClient.loginCourier(invalidRequest);

        assertEquals(400, response.statusCode(), WRONG_STATUS_CODE_400);

        CourierResponse errorResponse = response.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_LOGIN_MISSING_FIELD, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_LOGIN_MISSING_FIELD, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при неверных данных")
    @DisplayName("Авторизация с неверным логином")
    @Description("Проверка ошибки при авторизации с неверным логином")
    void loginWithWrongLogin() {
        CourierLoginRequest invalidRequest = CourierLoginRequest.builder()
                .login("wrong_" + testCourier.getLogin())
                .password(testCourier.getPassword())
                .build();

        Response response = courierClient.loginCourier(invalidRequest);

        assertEquals(404, response.statusCode(), WRONG_STATUS_CODE_404);

        CourierResponse errorResponse = response.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_LOGIN_NOT_FOUND, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_LOGIN_NOT_FOUND, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при неверных данных")
    @DisplayName("Авторизация с неверным паролем")
    @Description("Проверка ошибки при авторизации с неверным паролем")
    void loginWithWrongPassword() {
        CourierLoginRequest invalidRequest = CourierLoginRequest.builder()
                .login(testCourier.getLogin())
                .password("wrong_password")
                .build();

        Response response = courierClient.loginCourier(invalidRequest);

        assertEquals(404, response.statusCode(), WRONG_STATUS_CODE_404);

        CourierResponse errorResponse = response.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_LOGIN_NOT_FOUND, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_LOGIN_NOT_FOUND, errorResponse.getMessage()));
    }

    @Test
    @Story("Ошибка при неверных данных")
    @DisplayName("Авторизация несуществующего пользователя")
    @Description("Проверка ошибки при авторизации несуществующего пользователя")
    void loginWithNonExistentUser() {
        CourierLoginRequest invalidRequest = CourierLoginRequest.builder()
                .login("nonexistent_" + System.currentTimeMillis())
                .password("password123")
                .build();

        Response response = courierClient.loginCourier(invalidRequest);

        assertEquals(404, response.statusCode(), WRONG_STATUS_CODE_404);

        CourierResponse errorResponse = response.as(CourierResponse.class);
        assertEquals(ErrorMessage.COURIER_LOGIN_NOT_FOUND, errorResponse.getMessage(),
                wrongMessage(ErrorMessage.COURIER_LOGIN_NOT_FOUND, errorResponse.getMessage()));
    }
}