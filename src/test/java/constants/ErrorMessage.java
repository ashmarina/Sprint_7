package constants;

public class ErrorMessage {
    // Courier errors
    public static final String COURIER_CREATE_DUPLICATE = "Этот логин уже используется. Попробуйте другой.";
    public static final String COURIER_CREATE_MISSING_FIELD = "Недостаточно данных для создания учетной записи";
    public static final String COURIER_LOGIN_MISSING_FIELD = "Недостаточно данных для входа";
    public static final String COURIER_LOGIN_NOT_FOUND = "Учетная запись не найдена";
    public static final String COURIER_DELETE_MISSING_ID = "Недостаточно данных для удаления курьера";
    public static final String COURIER_DELETE_NOT_FOUND = "Курьера с таким id нет";

    // Order errors
    public static final String ORDER_ACCEPT_MISSING_ID = "Недостаточно данных для поиска";
    public static final String ORDER_ACCEPT_ORDER_NOT_FOUND = "Заказа с таким id не существует";
    public static final String ORDER_ACCEPT_COURIER_NOT_FOUND = "Курьера с таким id не существует";
    public static final String ORDER_ACCEPT_ALREADY_IN_PROGRESS = "Этот заказ уже в работе";
    public static final String ORDER_FINISH_CANNOT_COMPLETE = "Этот заказ нельзя завершить";
    public static final String ORDER_TRACK_MISSING_ID = "Недостаточно данных для поиска";
    public static final String ORDER_TRACK_NOT_FOUND = "Заказ не найден";
    public static final String ORDER_CANCEL_ALREADY_IN_PROGRESS = "Этот заказ уже в работе";
}