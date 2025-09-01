package prograsof.tiendaderopa.model;

public class Producto {
    
    // Atributos
    private String nombre;
    private double precio;
    private String categoria;

    // Constructor + Control de errores
    public Producto(String nombre, double precio, String categoria) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0");
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCategoria() {
        return categoria;
    }

    // Para mostrar los datos
    @Override
    public String toString() {
        return nombre + " (" + categoria + ") - $" + precio;
    }
}
