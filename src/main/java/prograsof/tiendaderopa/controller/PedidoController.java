package prograsof.tiendaderopa.controller;

import prograsof.tiendaderopa.model.Pedido;
import prograsof.tiendaderopa.model.Producto;
import prograsof.tiendaderopa.view.PedidoView;

public class PedidoController {
    // Atributos privados
    private Pedido pedido;
    private PedidoView view;

    // Setter
    public PedidoController(Pedido pedido, PedidoView view) {
        this.pedido = pedido;
        this.view = view;
    }

    // Métodos
    public void agregarProducto(Producto producto) {
        if (pedido.agregarProducto(producto)) {
            System.out.println("Producto agregado al carrito: " + producto.getNombre());
        }
    }

    public void eliminarProducto(Producto producto) {
        if (pedido.eliminarProducto(producto)) {
            System.out.println("🗑️Producto eliminado del carrito: " + producto.getNombre());
        }
    }

    public void mostrarPedido() {
        view.mostrarPedido(pedido);
    }
}
