package com.tienda.mapper;

import com.tienda.model.*;
import com.tienda.dto.*;

import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

public class MapperUtil {

    public static ProductoDTO toProductoDTO(Producto p) {
        return ProductoDTO.builder()
                .nombre(p.getNombre())
                .precio(p.getPrecio())
                .build();
    }

    public static PedidoDTO toPedidoDTO(Pedido pedido) {
        return PedidoDTO.builder()
                .id(pedido.getId())
                .clienteNombre(pedido.getCliente().getNombre())
                .fechaPedido(pedido.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .total(pedido.getTotal())
                .productos(pedido.getProductos().stream()
                        .map(MapperUtil::toProductoDTO)
                        .collect(Collectors.toList()))
                .build();
    }
}
