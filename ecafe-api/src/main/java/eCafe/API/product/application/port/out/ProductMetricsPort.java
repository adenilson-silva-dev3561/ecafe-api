package eCafe.API.product.application.port.out;

public interface ProductMetricsPort {
    void incrementCreated();
    void incrementUpdated();
    void incrementDeleted();
}
