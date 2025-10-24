package com.tienda.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data @Builder
public class PedidoDTO {
    private Long id;
    private String clienteNombre;
    private String fechaPedido;
    private Double total;
    private List<ProductoDTO> productos;
}
