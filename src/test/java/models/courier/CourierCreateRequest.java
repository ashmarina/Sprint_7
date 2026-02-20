package models.courier;

import java.util.Objects;

public class CourierCreateRequest {
    private String login;
    private String password;
    private String firstName;

    public CourierCreateRequest() {
    }

    public CourierCreateRequest(String login, String password, String firstName) {
        this.login = login;
        this.password = password;
        this.firstName = firstName;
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

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CourierCreateRequest that = (CourierCreateRequest) o;
        return Objects.equals(login, that.login) &&
                Objects.equals(password, that.password) &&
                Objects.equals(firstName, that.firstName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(login, password, firstName);
    }

    @Override
    public String toString() {
        return "CourierCreateRequest{" +
                "login='" + login + '\'' +
                ", password='" + password + '\'' +
                ", firstName='" + firstName + '\'' +
                '}';
    }

    public static CourierCreateRequestBuilder builder() {
        return new CourierCreateRequestBuilder();
    }

    public static class CourierCreateRequestBuilder {
        private String login;
        private String password;
        private String firstName;

        public CourierCreateRequestBuilder login(String login) {
            this.login = login;
            return this;
        }

        public CourierCreateRequestBuilder password(String password) {
            this.password = password;
            return this;
        }

        public CourierCreateRequestBuilder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public CourierCreateRequest build() {
            return new CourierCreateRequest(login, password, firstName);
        }
    }
}