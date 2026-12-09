package eCafe.API.product.application.port.out;

import eCafe.API.product.domain.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    List<Product> findAll();
    Optional<Product> findById(Long id);
    void delete(Product product);
    boolean existsByNameIgnoreCase(String name);
    List<Product> findByCategoryId(Long categoryId);
    List<Product> findByNameContainingIgnoreCase(String name);
    Optional<Product> findByNameIgnoreCase(String name);
}
