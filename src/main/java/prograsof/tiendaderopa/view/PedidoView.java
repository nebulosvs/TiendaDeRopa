package prograsof.tiendaderopa.view;   

import prograsof.tiendaderopa.model.Pedido;
import prograsof.tiendaderopa.model.Producto;

import java.util.List;

public class PedidoView {

    public void mostrarPedido(Pedido pedido) {
        if (pedido == null) {
            System.out.println("El pedido no existe.");
            return;
        }

        List<Producto> productos = pedido.getProductos();
        if (productos.isEmpty()) {
            System.out.println("🛒El carrito está vacío.");
        } else {
            System.out.println("🛒Carrito de compras:");
            for (int i = 0; i < productos.size(); i++) {
                System.out.println("[" + i + "] " + productos.get(i));
            }
            System.out.println("💰Total: $" + pedido.calcularTotal());
        }
    }
}
