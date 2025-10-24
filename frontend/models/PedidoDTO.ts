import { ProductoDTO } from "./ProductoDTO.js";

export interface PedidoDTO {
    id: number;
    clienteNombre: string;
    fechaPedido: string;
    total: number;
    productos: ProductoDTO[];
}
