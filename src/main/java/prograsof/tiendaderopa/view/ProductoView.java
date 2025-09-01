package prograsof.tiendaderopa.view;

import prograsof.tiendaderopa.model.Producto;
import java.util.List;

public class ProductoView {

    public void mostrarProductos(List<Producto> productos) {
        if (productos == null || productos.isEmpty()) {
            System.out.println("No hay productos disponibles.");
            return;
        }
        System.out.println("📦Lista de productos:");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println("[" + i + "] " + productos.get(i));
        }
    }
}
