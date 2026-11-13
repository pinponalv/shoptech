package com.companny.pinponalv.shoptech.dto;

import java.math.BigDecimal;

public record ProductUpdateRequest(
        String name,
        String description,
        BigDecimal price,
        Integer stock,
        String productImageUrl,
        CategoryIdRequest id
) {
}
