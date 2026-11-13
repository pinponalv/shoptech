package com.companny.pinponalv.shoptech.dto;

import com.companny.pinponalv.shoptech.model.Categorys;

import java.math.BigDecimal;

public record ProductsResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        String sku,
        Boolean available,
        Integer stock,
        String productImageUrl,
        Categorys category
) {
}
