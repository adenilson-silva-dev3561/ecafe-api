package eCafe.API.customers.application.port.out;

public interface KeycloakPort {
    String createUser(String name, String email, String password);
}