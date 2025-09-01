package prograsof.tiendaderopa.controller;

import prograsof.tiendaderopa.model.Producto;
import prograsof.tiendaderopa.view.ProductoView;

import java.util.ArrayList;
import java.util.List;

public class ProductoController {
    // Atributos privados
    private List<Producto> productos;
    private ProductoView view;

    // Constructor
    public ProductoController(ProductoView view) {
        this.productos = new ArrayList<>();
        this.view = view;
    }

    //Metodos 
    public void agregarProducto(String nombre, double precio, String categoria) {
        try {
            Producto p = new Producto(nombre, precio, categoria);
            productos.add(p);
            System.out.println("Producto agregado: " + p);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al agregar producto: " + e.getMessage());
        }
    }

    // Getter
    public List<Producto> getProductos() {
        return new ArrayList<>(productos); // copia segura
    }

    public void mostrarProductos() {
        view.mostrarProductos(productos);
    }
}
