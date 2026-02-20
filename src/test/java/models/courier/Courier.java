package models.courier;

public class Courier {
    private Integer id;
    private CourierCreateRequest credentials;
    private CourierLoginRequest loginCredentials;

    private Courier(Builder builder) {
        this.id = builder.id;
        this.credentials = builder.credentials;
        this.loginCredentials = builder.loginCredentials;
    }

    public Integer getId() {
        return id;
    }

    public CourierCreateRequest getCredentials() {
        return credentials;
    }

    public CourierLoginRequest getLoginCredentials() {
        return loginCredentials;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Integer id;
        private CourierCreateRequest credentials;
        private CourierLoginRequest loginCredentials;

        public Builder id(Integer id) {
            this.id = id;
            return this;
        }

        public Builder credentials(CourierCreateRequest credentials) {
            this.credentials = credentials;
            return this;
        }

        public Builder loginCredentials(CourierLoginRequest loginCredentials) {
            this.loginCredentials = loginCredentials;
            return this;
        }

        public Courier build() {
            return new Courier(this);
        }
    }
}