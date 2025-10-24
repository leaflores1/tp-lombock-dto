package com.tienda.dto;

import lombok.Builder;
import lombok.Data;

@Data @Builder
public class ProductoDTO {
    private String nombre;
    private Double precio;
}
