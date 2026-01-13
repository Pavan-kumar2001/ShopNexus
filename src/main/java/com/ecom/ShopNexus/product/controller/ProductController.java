package com.ecom.ShopNexus.product.controller;

import com.ecom.ShopNexus.product.dto.PageResponse;
import com.ecom.ShopNexus.product.dto.ProductRequest;
import com.ecom.ShopNexus.product.dto.ProductResponse;
import com.ecom.ShopNexus.product.entity.Product;
import com.ecom.ShopNexus.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(req));
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<ProductResponse>> createBulk(@RequestBody List<ProductRequest> reqs) {
        System.out.println(reqs);
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.createAll(reqs));
    }

    @GetMapping
    @Cacheable(value = "products", key = "'all'")
    public List<ProductResponse> getAll() {
        return productService.getAll();
    }

    //Pagination
    @GetMapping("/page")
    public Page<Product> getProductsByPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return productService.getAllByPagination(page, size);
    }



    @GetMapping("/{id}")
    @Cacheable(value = "products", key = "#id")
    public ProductResponse getById(@PathVariable Long id) {
        return productService.getById(id);
    }

    @PutMapping("/{id}")
    @CachePut(value = "products", key = "#id")
    @CacheEvict(value = "products", key = "'all'")
    public ProductResponse update(@PathVariable Long id,
                                  @RequestBody ProductRequest req) {
        return productService.update(id, req);
    }


    @DeleteMapping("/{id}")
    @Caching(evict ={
            @CacheEvict(value = "products",key = "#id"),
            @CacheEvict(value = "products", key = "'all'")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
