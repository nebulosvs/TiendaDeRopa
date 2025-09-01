package prograsof.tiendaderopa.controller;

import prograsof.tiendaderopa.model.Pedido;
import prograsof.tiendaderopa.model.Producto;
import prograsof.tiendaderopa.view.PedidoView;

public class CarritoController {
    // Atributos privados
    private Pedido pedido;
    private PedidoView view;

    // Constructor
    public CarritoController(Pedido pedido, PedidoView view) {
        this.pedido = pedido;
        this.view = view;
    }

    // Métodos
    // No se puede agregar/eliminar un producto null
    // De lo contrario, puede proceder
    
    public void agregarProducto(Producto producto) {
        if (producto == null) {
            System.out.println("No se puede agregar un producto nulo.");
            return;
        }
        if (pedido.agregarProducto(producto)) {
            System.out.println("Producto agregado al carrito: " + producto.getNombre());
        }
    }

    public void eliminarProducto(Producto producto) {
        if (producto == null) {
            System.out.println("No se puede eliminar un producto nulo.");
            return;
        }
        if (pedido.eliminarProducto(producto)) {
            System.out.println("🗑Producto eliminado del carrito: " + producto.getNombre());
        }
    }

    public void mostrarCarrito() {
        view.mostrarPedido(pedido);
    }

    public Pedido getPedido() {
        return pedido;
    }
}
