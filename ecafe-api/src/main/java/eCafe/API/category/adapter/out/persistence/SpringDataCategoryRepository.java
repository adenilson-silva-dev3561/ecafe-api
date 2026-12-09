package eCafe.API.category.adapter.out.persistence;

import eCafe.API.category.domain.model.Category;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataCategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByNameIgnoreCase(String name);

    @NonNull
    Optional<Category> findById(@NonNull Long id);

    Optional<Category> findByNameIgnoreCase(String name);

}