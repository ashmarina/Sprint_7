package constants;

public class TestFailMessage {
    // Базовое сообщение
    public static final String ASSERTION_FAILED = "Фактический результат не соответствует ожидаемому";

    // Сообщения для статус кодов
    public static final String WRONG_STATUS_CODE = ASSERTION_FAILED + ": статус код";
    public static final String WRONG_STATUS_CODE_200 = WRONG_STATUS_CODE + " должен быть 200";
    public static final String WRONG_STATUS_CODE_201 = WRONG_STATUS_CODE + " должен быть 201";
    public static final String WRONG_STATUS_CODE_400 = WRONG_STATUS_CODE + " должен быть 400";
    public static final String WRONG_STATUS_CODE_404 = WRONG_STATUS_CODE + " должен быть 404";
    public static final String WRONG_STATUS_CODE_409 = WRONG_STATUS_CODE + " должен быть 409";

    // Сообщения для тела ответа
    public static final String WRONG_RESPONSE_BODY = ASSERTION_FAILED + ": тело ответа";
    public static final String WRONG_MESSAGE = ASSERTION_FAILED + ": сообщение об ошибке";
    public static final String MISSING_FIELD = ASSERTION_FAILED + ": отсутствует обязательное поле";

    // Сообщения для полей
    public static final String OK_FALSE = ASSERTION_FAILED + ": поле ok должно быть true";
    public static final String ID_NULL = ASSERTION_FAILED + ": id не должен быть null";
    public static final String TRACK_NULL = ASSERTION_FAILED + ": track не должен быть null";
    public static final String ORDERS_EMPTY = ASSERTION_FAILED + ": список заказов не должен быть пустым";

    // Форматированные сообщения (с подстановкой значений)
    public static String wrongMessage(String expected, String actual) {
        return String.format("%s. Ожидалось: '%s', но получено: '%s'",
                WRONG_MESSAGE, expected, actual);
    }

    public static String wrongStatusCode(int expected, int actual) {
        return String.format("%s. Ожидался %d, но получен %d",
                WRONG_STATUS_CODE, expected, actual);
    }

    // Добавленный метод для проверки полей
    public static String wrongField(String fieldName, Object expected, Object actual) {
        return String.format("%s: поле '%s'. Ожидалось: %s, но получено: %s",
                ASSERTION_FAILED, fieldName, expected, actual);
    }
}