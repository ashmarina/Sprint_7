package models.order;

import constants.Color;

import java.util.List;
import java.util.Objects;

public class OrderCreateRequest {
    private String firstName;
    private String lastName;
    private String address;
    private Integer metroStation;
    private String phone;
    private Integer rentTime;
    private String deliveryDate;
    private String comment;
    private List<Color> color;

    public OrderCreateRequest() {
    }

    public OrderCreateRequest(String firstName, String lastName, String address, Integer metroStation,
                              String phone, Integer rentTime, String deliveryDate, String comment,
                              List<Color> color) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.rentTime = rentTime;
        this.deliveryDate = deliveryDate;
        this.comment = comment;
        this.color = color;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getMetroStation() {
        return metroStation;
    }

    public void setMetroStation(Integer metroStation) {
        this.metroStation = metroStation;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getRentTime() {
        return rentTime;
    }

    public void setRentTime(Integer rentTime) {
        this.rentTime = rentTime;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public List<Color> getColor() {
        return color;
    }

    public void setColor(List<Color> color) {
        this.color = color;
    }

    // Метод для создания копии с новыми цветами
    public OrderCreateRequest withColors(List<Color> newColors) {
        return new OrderCreateRequest(
                this.firstName,
                this.lastName,
                this.address,
                this.metroStation,
                this.phone,
                this.rentTime,
                this.deliveryDate,
                this.comment,
                newColors
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderCreateRequest that = (OrderCreateRequest) o;
        return Objects.equals(firstName, that.firstName) &&
                Objects.equals(lastName, that.lastName) &&
                Objects.equals(address, that.address) &&
                Objects.equals(metroStation, that.metroStation) &&
                Objects.equals(phone, that.phone) &&
                Objects.equals(rentTime, that.rentTime) &&
                Objects.equals(deliveryDate, that.deliveryDate) &&
                Objects.equals(comment, that.comment) &&
                Objects.equals(color, that.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, address, metroStation, phone, rentTime, deliveryDate, comment, color);
    }

    @Override
    public String toString() {
        return "OrderCreateRequest{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", address='" + address + '\'' +
                ", metroStation=" + metroStation +
                ", phone='" + phone + '\'' +
                ", rentTime=" + rentTime +
                ", deliveryDate='" + deliveryDate + '\'' +
                ", comment='" + comment + '\'' +
                ", color=" + color +
                '}';
    }

    public static OrderCreateRequestBuilder builder() {
        return new OrderCreateRequestBuilder();
    }

    // Метод для создания заказа по умолчанию
    public static OrderCreateRequest createDefault() {
        return OrderCreateRequest.builder()
                .firstName("Иван")
                .lastName("Иванович")
                .address("Чертановская, 32")
                .metroStation(5)
                .phone("+7 999 666 08 80")
                .rentTime(5)
                .deliveryDate("2026-06-06")
                .comment("Оставить у двери")
                .build();
    }

    public static class OrderCreateRequestBuilder {
        private String firstName;
        private String lastName;
        private String address;
        private Integer metroStation;
        private String phone;
        private Integer rentTime;
        private String deliveryDate;
        private String comment;
        private List<Color> color;

        public OrderCreateRequestBuilder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public OrderCreateRequestBuilder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public OrderCreateRequestBuilder address(String address) {
            this.address = address;
            return this;
        }

        public OrderCreateRequestBuilder metroStation(Integer metroStation) {
            this.metroStation = metroStation;
            return this;
        }

        public OrderCreateRequestBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public OrderCreateRequestBuilder rentTime(Integer rentTime) {
            this.rentTime = rentTime;
            return this;
        }

        public OrderCreateRequestBuilder deliveryDate(String deliveryDate) {
            this.deliveryDate = deliveryDate;
            return this;
        }

        public OrderCreateRequestBuilder comment(String comment) {
            this.comment = comment;
            return this;
        }

        public OrderCreateRequestBuilder color(List<Color> color) {
            this.color = color;
            return this;
        }

        public OrderCreateRequest build() {
            return new OrderCreateRequest(firstName, lastName, address, metroStation,
                    phone, rentTime, deliveryDate, comment, color);
        }
    }
}