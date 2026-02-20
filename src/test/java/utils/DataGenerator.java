package utils;

import models.courier.CourierCreateRequest;
import models.order.OrderCreateRequest;
import constants.Color;

import java.util.List;

public class DataGenerator {

    public static CourierCreateRequest generateUniqueCourier() {
        long timestamp = System.currentTimeMillis();
        return CourierCreateRequest.builder()
                .login("courier_" + timestamp)
                .password("password_" + timestamp)
                .firstName("FirstName_" + timestamp)
                .build();
    }

    public static OrderCreateRequest generateOrder() {
        return OrderCreateRequest.createDefault();
    }

    public static OrderCreateRequest generateOrderWithColors(List<Color> colors) {
        return OrderCreateRequest.createDefault().withColors(colors);
    }
}