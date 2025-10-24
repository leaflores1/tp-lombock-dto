package com.tienda.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Pedido {
    private Long id;
    private Cliente cliente;
    private List<Producto> productos;
    private LocalDate fecha;
    private Double total;
}
