package models.courier;

import java.util.Objects;

public class CourierLoginRequest {
    private String login;
    private String password;

    public CourierLoginRequest() {
    }

    public CourierLoginRequest(String login, String password) {
        this.login = login;
        this.password = password;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public static CourierLoginRequest from(CourierCreateRequest createRequest) {
        return new CourierLoginRequest(createRequest.getLogin(), createRequest.getPassword());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CourierLoginRequest that = (CourierLoginRequest) o;
        return Objects.equals(login, that.login) &&
                Objects.equals(password, that.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(login, password);
    }

    @Override
    public String toString() {
        return "CourierLoginRequest{" +
                "login='" + login + '\'' +
                ", password='" + password + '\'' +
                '}';
    }

    public static CourierLoginRequestBuilder builder() {
        return new CourierLoginRequestBuilder();
    }

    public static class CourierLoginRequestBuilder {
        private String login;
        private String password;

        public CourierLoginRequestBuilder login(String login) {
            this.login = login;
            return this;
        }

        public CourierLoginRequestBuilder password(String password) {
            this.password = password;
            return this;
        }

        public CourierLoginRequest build() {
            return new CourierLoginRequest(login, password);
        }
    }
}