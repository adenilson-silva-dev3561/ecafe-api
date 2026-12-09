package eCafe.API.product.adapter.out.persistence;

import eCafe.API.product.domain.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataProductRepository extends JpaRepository<Product, Long> {

    boolean existsByNameIgnoreCase(String name);


    List<Product> findByCategoryId(Long categoryId);

    List<Product>findByNameContainingIgnoreCase(String name);

    Optional<Product> findByNameIgnoreCase(String name);
}
