package eCafe.API.product.application.port.in;

import eCafe.API.product.application.dto.ProductRequest;
import eCafe.API.product.application.dto.ProductResponse;

import java.util.List;

public interface ProductUseCase {

    ProductResponse create(ProductRequest request);

    ProductResponse update(Long id, ProductRequest request);

    List<ProductResponse> findAll();

    ProductResponse findById(Long id);

    List<ProductResponse> productCategoryId(Long id);

    List<ProductResponse>findByNameContains(String name);

    void deleteById(Long id);
}
