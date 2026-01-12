package com.ecom.ShopNexus.product.service;

import com.ecom.ShopNexus.product.dto.*;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface ProductService {

    ProductResponse create(ProductRequest request);
    List<ProductResponse> getAll();
    ProductResponse getById(Long id);
    ProductResponse update(Long id, ProductRequest request);
    void delete(Long id);

    @Nullable List<ProductResponse> createAll(List<ProductRequest> reqs);
}
