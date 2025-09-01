package prograsof.tiendaderopa.command;

import prograsof.tiendaderopa.model.*;
import prograsof.tiendaderopa.model.discountmanager.*;

// Aqui se aplica el descuento que se calculó en el modelo
public class DescuentoCategoriaCommand implements Command {
    // Atributos privados
    private String categoria;
    private double porcentaje;

    // Constructor
    // Si la categoria esta vacia, lanza el control de errores
    // Si el porcentaje indicado no está entre 0 y 100, lanza control de errores
    // De lo contrario, setea los datos ingresados
    public DescuentoCategoriaCommand(String categoria, double porcentaje) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía");
        }
        if (porcentaje <= 0 || porcentaje >= 100) {
            throw new IllegalArgumentException("El porcentaje debe ser válido");
        }
        this.categoria = categoria;
        this.porcentaje = porcentaje;
    }

    // Método
    // Si el producto es nulo/vacío, lanza control de errores
    // De lo contrario, se envuelve al producto para poder usar Decorator 
    // Y se crea el objeto decorador (DescuentoCategoria), el cual se encarga de confirmar que pertenezca a la categoria y aplicar el descuento
    // De lo contrario, devuelve el precio sin cambios
    @Override
    public double ejecutar(Producto producto) {
        if (producto == null) {
            System.out.println("Producto nulo, no se puede aplicar descuento por categoría.");
            return 0;
        }
        Component componente = new ProductoComponente(producto);
        Component conDescuento = new DescuentoCategoria(componente, categoria, porcentaje);
        return conDescuento.getPrecio();
    }
}
