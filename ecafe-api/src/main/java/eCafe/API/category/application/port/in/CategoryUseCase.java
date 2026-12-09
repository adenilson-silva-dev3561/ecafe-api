package eCafe.API.category.application.port.in;

import eCafe.API.category.application.dto.CategoryRequest;
import eCafe.API.category.application.dto.CategoryResponse;

import java.util.List;

public interface CategoryUseCase {

    CategoryResponse create(CategoryRequest request);

    CategoryResponse updateCategory(Long id, CategoryRequest request );

    List<CategoryResponse> findAll();

    CategoryResponse categoryId(Long id);

    void deleteById(Long id);

}
