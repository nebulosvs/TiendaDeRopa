package prograsof.tiendaderopa.command;

import prograsof.tiendaderopa.model.*;
import prograsof.tiendaderopa.model.discountmanager.*;

// Aqui se aplica el descuento que se calculó en el modelo
public class DescuentoFijoCommand implements Command {
    // Atributo privado
    private double porcentaje;

    // Constructor
    // Si el porcentaje no está entre 0 y 100, lanza control de errores
    // De lo contrario, setea el porcentaje
    public DescuentoFijoCommand(double porcentaje) {
        if (porcentaje <= 0 || porcentaje >= 100) {
            throw new IllegalArgumentException("El porcentaje debe ser mayor que 0 y menor que 100");
        }
        this.porcentaje = porcentaje;
    }

    // Método
    // Si el producto es nulo/vacío, lanza control de errores
    // De lo contrario, se envuelve al producto para poder usar Decorator 
    // Y se crea el objeto decorador (DescuentoFijo), el cual se encarga de aplicar el descuento
    // De lo contrario, devuelve el precio sin cambios
    @Override
    public double ejecutar(Producto producto) {
        if (producto == null) {
            System.out.println("Producto nulo, no se puede aplicar descuento fijo.");
            return 0;
        }
        Component componente = new ProductoComponente(producto);
        Component conDescuento = new DescuentoFijo(componente, porcentaje);
        return conDescuento.getPrecio();
    }
}
