package com.ecom.ShopNexus.product.service;

import com.ecom.ShopNexus.product.dto.*;
import com.ecom.ShopNexus.product.entity.Product;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    ProductResponse create(ProductRequest request);
    List<ProductResponse> getAll();
    ProductResponse getById(Long id);
    ProductResponse update(Long id, ProductRequest request);
    void delete(Long id);
    Page<Product> getAllByPagination(int page, int size);
    @Nullable List<ProductResponse> createAll(List<ProductRequest> reqs);
}
