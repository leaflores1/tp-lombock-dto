package com.tienda.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tienda.dto.PedidoDTO;
import com.tienda.mapper.MapperUtil;
import com.tienda.model.Cliente;
import com.tienda.model.Pedido;
import com.tienda.model.Producto;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet(name = "PedidoServlet", urlPatterns = {"/api/pedidos/*"})
public class PedidoServlet extends HttpServlet {

    private final ObjectMapper mapper = new ObjectMapper();
    private final List<Pedido> pedidos = crearPedidosDemo();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        resp.setHeader("Access-Control-Allow-Origin", "*"); // habilita CORS

        String pathInfo = req.getPathInfo(); // puede ser null o "/1"
        if (pathInfo == null || pathInfo.equals("/")) {
            // devuelve la lista completa
            List<PedidoDTO> dtoList = pedidos.stream()
                    .map(MapperUtil::toPedidoDTO)
                    .toList();
            mapper.writeValue(resp.getWriter(), dtoList);
        } else {
            // devuelve un pedido específico por ID
            try {
                Long id = Long.parseLong(pathInfo.substring(1));
                Pedido pedido = pedidos.stream()
                        .filter(p -> p.getId().equals(id))
                        .findFirst()
                        .orElse(null);

                if (pedido != null) {
                    PedidoDTO dto = MapperUtil.toPedidoDTO(pedido);
                    mapper.writeValue(resp.getWriter(), dto);
                } else {
                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    resp.getWriter().write("{\"error\":\"Pedido no encontrado\"}");
                }
            } catch (NumberFormatException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("{\"error\":\"ID inválido\"}");
            }
        }
    }

    private List<Pedido> crearPedidosDemo() {
        Cliente c1 = Cliente.builder().id(1L).nombre("Juan Pérez").email("juan@correo.com").build();
        Cliente c2 = Cliente.builder().id(2L).nombre("María Gómez").email("maria@correo.com").build();
        Cliente c3 = Cliente.builder().id(3L).nombre("Carlos López").email("carlos@correo.com").build();

        Producto p1 = Producto.builder().id(1L).nombre("Café").categoria("Bebidas").precio(1500.0).build();
        Producto p2 = Producto.builder().id(2L).nombre("Tostado").categoria("Comidas").precio(2500.0).build();
        Producto p3 = Producto.builder().id(3L).nombre("Jugo Natural").categoria("Bebidas").precio(1800.0).build();
        Producto p4 = Producto.builder().id(4L).nombre("Medialuna").categoria("Panadería").precio(900.0).build();

        Pedido pedido1 = Pedido.builder()
                .id(1L)
                .cliente(c1)
                .productos(List.of(p1, p2))
                .fecha(LocalDate.now())
                .total(4000.0)
                .build();

        Pedido pedido2 = Pedido.builder()
                .id(2L)
                .cliente(c2)
                .productos(List.of(p3))
                .fecha(LocalDate.now().minusDays(1))
                .total(1800.0)
                .build();

        Pedido pedido3 = Pedido.builder()
                .id(3L)
                .cliente(c3)
                .productos(List.of(p4, p1, p3))
                .fecha(LocalDate.now().minusDays(2))
                .total(4200.0)
                .build();

        return List.of(pedido1, pedido2, pedido3);
    }





}
