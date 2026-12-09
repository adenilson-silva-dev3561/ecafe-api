package eCafe.API.product.adapter.out.persistence;

import eCafe.API.product.application.port.out.ProductRepository;
import eCafe.API.product.domain.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProductPersistenceAdapter implements ProductRepository {
    private final SpringDataProductRepository repository;
    public Product save(Product product) { return repository.save(product); }
    public List<Product> findAll() { return repository.findAll(); }
    public Optional<Product> findById(Long id) { return repository.findById(id); }
    public void delete(Product product) { repository.delete(product); }
    public boolean existsByNameIgnoreCase(String name) { return repository.existsByNameIgnoreCase(name); }
    public List<Product> findByCategoryId(Long categoryId) { return repository.findByCategoryId(categoryId); }
    public List<Product> findByNameContainingIgnoreCase(String name) { return repository.findByNameContainingIgnoreCase(name); }
    public Optional<Product> findByNameIgnoreCase(String name) { return repository.findByNameIgnoreCase(name); }
}
