package eCafe.API.category.adapter.out.persistence;

import eCafe.API.category.application.port.out.CategoryRepository;
import eCafe.API.category.domain.model.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CategoryPersistenceAdapter implements CategoryRepository {
    private final SpringDataCategoryRepository repository;
    public Category save(Category category) { return repository.save(category); }
    public List<Category> findAll() { return repository.findAll(); }
    public Optional<Category> findById(Long id) { return repository.findById(id); }
    public void delete(Category category) { repository.delete(category); }
    public boolean existsByNameIgnoreCase(String name) { return repository.existsByNameIgnoreCase(name); }
    public Optional<Category> findByNameIgnoreCase(String name) { return repository.findByNameIgnoreCase(name); }
}
