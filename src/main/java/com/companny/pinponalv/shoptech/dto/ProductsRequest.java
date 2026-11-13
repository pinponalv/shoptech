package com.companny.pinponalv.shoptech.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductsRequest (
        @NotBlank(message = "el nombre no puede estar en blanco")
        String name,
        @NotBlank(message = "la descripcion no puede estar en blanco")
        String description,
        @NotNull(message = "el precio no puede estar vacio")
        BigDecimal price,
        @NotNull(message = "el stock no puede estar vacio")
        Integer stock,
        @NotNull(message = "la categoria no puede estar vacia")
        CategoryIdRequest id
){
}
