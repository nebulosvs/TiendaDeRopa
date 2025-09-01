package prograsof.tiendaderopa.model.discountmanager;

import prograsof.tiendaderopa.model.Producto;

// Clase que implementa componente, para poder usar Decorator
public class ProductoComponente implements Component {
    // Atibuto privado
    private Producto producto;

    // Constrcutor
    public ProductoComponente(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        this.producto = producto;
    }

    // Getters
    @Override
    public double getPrecio() {
        return producto.getPrecio();
    }

    @Override
    public String getDescripcion() {
        return producto.toString();
    }

    public String getCategoria() {
        return producto.getCategoria();
    }
}
