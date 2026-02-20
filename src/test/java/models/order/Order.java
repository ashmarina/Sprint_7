package models.order;

public class Order {
    private Integer id;
    private Integer track;
    private OrderCreateRequest orderData;

    private Order(Builder builder) {
        this.id = builder.id;
        this.track = builder.track;
        this.orderData = builder.orderData;
    }

    public Integer getId() {
        return id;
    }

    public Integer getTrack() {
        return track;
    }

    public OrderCreateRequest getOrderData() {
        return orderData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Integer id;
        private Integer track;
        private OrderCreateRequest orderData;

        public Builder id(Integer id) {
            this.id = id;
            return this;
        }

        public Builder track(Integer track) {
            this.track = track;
            return this;
        }

        public Builder orderData(OrderCreateRequest orderData) {
            this.orderData = orderData;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }
}