import type { PedidoDTO } from "./models/PedidoDTO.js";

const API_URL = "http://localhost:8080/api/pedidos";

async function getPedidos(): Promise<PedidoDTO[]> {
    const resp = await fetch(API_URL);
    if (!resp.ok) throw new Error("Error al obtener pedidos");
    return resp.json();
}

async function mostrarPedidos() {
    const tbody = document.querySelector("#tbody") as HTMLTableSectionElement;
    tbody.innerHTML = "<tr><td colspan='4'>Cargando...</td></tr>";

    try {
        const pedidos = await getPedidos();
        tbody.innerHTML = pedidos.map(p => `
      <tr>
        <td>${p.fechaPedido}</td>
        <td>${p.clienteNombre}</td>
        <td>$${p.total.toFixed(2)}</td>
        <td><button data-id="${p.id}" class="btn-ver">Ver Detalle</button></td>
      </tr>
    `).join("");


        tbody.querySelectorAll<HTMLButtonElement>(".btn-ver").forEach(btn => {
            btn.onclick = async () => {
                const id = Number(btn.dataset.id);
                const pedido = await getPedido(id);
                alert(`Pedido #${pedido.id}\nCliente: ${pedido.clienteNombre}\nProductos:\n` +
                    pedido.productos.map(p => `• ${p.nombre} ($${p.precio})`).join("\n"));
            };
        });

    } catch (error) {
        tbody.innerHTML = `<tr><td colspan='4'>Error: ${(error as Error).message}</td></tr>`;
    }
}

async function getPedido(id: number): Promise<PedidoDTO> {
    const resp = await fetch(`${API_URL}/${id}`);
    if (!resp.ok) throw new Error("Error al obtener pedido");
    return resp.json();
}

// Hacer visible desde HTML
(window as any).mostrarPedidos = mostrarPedidos;
