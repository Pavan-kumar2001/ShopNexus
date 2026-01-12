package com.ecom.ShopNexus.product.dto;

import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;
}
