package com.ecom.ShopNexus.product.repository;

import com.ecom.ShopNexus.product.dto.PageResponse;
import com.ecom.ShopNexus.product.dto.ProductResponse;
import com.ecom.ShopNexus.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
