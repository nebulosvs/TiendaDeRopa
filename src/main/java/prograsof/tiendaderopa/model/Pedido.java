package prograsof.tiendaderopa.model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    
    // Atributo
    private List<Producto> productos;

    // Instancia, creación del carrito
    public Pedido() {
        productos = new ArrayList<>();
    }
    
    // Métodos
    // Agregar productos al carrito + control de errores
    public boolean agregarProducto(Producto producto) {
        if (producto == null) {
            System.out.println("No se puede agregar un producto nulo");
            return false;
        }
        if (productos.contains(producto)) {
            System.out.println("El producto ya está en el carrito");
            return false;
        }
        productos.add(producto);
        return true;
    }

    // Eliminar productos del carrito + control de errores
    public boolean eliminarProducto(Producto producto) {
        if (producto == null) {
            System.out.println("No se puede eliminar un producto nulo");
            return false;
        }
        if (!productos.contains(producto)) {
            System.out.println("El producto no está en el carrito");
            return false;
        }
        productos.remove(producto);
        return true;
    }

    // Getter
    public List<Producto> getProductos() {
        return new ArrayList<>(productos); // retorno seguro
    }

    // Calcular el precio del carrito
    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }
}
