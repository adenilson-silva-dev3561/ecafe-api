package eCafe.API.customers.application.port.out;

public interface KeycloakService {

    String createUser(String name, String email, String password);
    String getAccessToken();
}
