package constants;

public class Endpoints {
    public static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";
    public static final String BASE_PATH = "/api/v1";

    public static final String COURIER = BASE_PATH + "/courier";
    public static final String COURIER_LOGIN = COURIER + "/login";
    public static final String COURIER_ID = COURIER + "/{id}";

    public static final String ORDERS = BASE_PATH + "/orders";
    public static final String ORDERS_ACCEPT = ORDERS + "/accept/{id}";
    public static final String ORDERS_TRACK = ORDERS + "/track";
    public static final String ORDERS_CANCEL = ORDERS + "/cancel";
    public static final String ORDERS_FINISH = ORDERS + "/finish/{id}";
}