package prograsof.tiendaderopa;

import prograsof.tiendaderopa.controller.*;
import prograsof.tiendaderopa.model.*;
import prograsof.tiendaderopa.view.*;
import prograsof.tiendaderopa.command.*;

import java.util.List;
import java.util.Scanner;

// Este es nuestro Main, aquí se genera el menú interactivo
public class TiendaDeRopa {
    public static void main(String[] args) {
        // Inicialización MVC
        ProductoView productoView = new ProductoView();
        PedidoView pedidoView = new PedidoView();

        ProductoController productoController = new ProductoController(productoView);
        Pedido pedido = new Pedido();
        CarritoController carritoController = new CarritoController(pedido, pedidoView);

        Invoker invoker = new Invoker();
        Scanner scanner = new Scanner(System.in);

        // Catálogo inicial
        productoController.agregarProducto("Camiseta", 25.0, "Ropa");
        productoController.agregarProducto("Pantalón", 40.0, "Ropa");
        productoController.agregarProducto("Zapatillas", 60.0, "Calzado");

        boolean salir = false;
        while (!salir) {
            try {
                System.out.println("\n===== 🛍️ MENÚ TIENDA DE ROPA =====");
                System.out.println("1. Listar productos disponibles");
                System.out.println("2. Agregar producto al carrito");
                System.out.println("3. Eliminar producto del carrito");
                System.out.println("4. Ver carrito");
                System.out.println("5. Aplicar descuento fijo");
                System.out.println("6. Aplicar descuento por categoría");
                System.out.println("7. Salir");
                System.out.print("Seleccione una opción: ");

                int opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1 -> productoController.mostrarProductos();

                    case 2 -> {
                        productoController.mostrarProductos();
                        System.out.print("Ingrese índice del producto a agregar: ");
                        int idx = Integer.parseInt(scanner.nextLine());
                        List<Producto> lista = productoController.getProductos();
                        if (idx >= 0 && idx < lista.size()) {
                            carritoController.agregarProducto(lista.get(idx));
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    }

                    case 3 -> {
                        carritoController.mostrarCarrito();
                        System.out.print("Ingrese índice del producto a eliminar: ");
                        int idx = Integer.parseInt(scanner.nextLine());
                        List<Producto> lista = carritoController.getPedido().getProductos();
                        if (idx >= 0 && idx < lista.size()) {
                            carritoController.eliminarProducto(lista.get(idx));
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    }

                    case 4 -> carritoController.mostrarCarrito();

                    case 5 -> {
                        carritoController.mostrarCarrito();
                        System.out.print("Ingrese índice del producto: ");
                        int idx = Integer.parseInt(scanner.nextLine());
                        List<Producto> lista = carritoController.getPedido().getProductos();
                        if (idx >= 0 && idx < lista.size()) {
                            System.out.print("Ingrese porcentaje de descuento: ");
                            double porcentaje = Double.parseDouble(scanner.nextLine());
                            invoker.addCommand(new DescuentoFijoCommand(porcentaje));
                            invoker.ejecutarComandos(lista.get(idx));
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    }

                    case 6 -> {
                        carritoController.mostrarCarrito();
                        System.out.print("Ingrese índice del producto: ");
                        int idx = Integer.parseInt(scanner.nextLine());
                        List<Producto> lista = carritoController.getPedido().getProductos();
                        if (idx >= 0 && idx < lista.size()) {
                            System.out.print("Ingrese categoría: ");
                            String categoria = scanner.nextLine();
                            System.out.print("Ingrese porcentaje de descuento: ");
                            double porcentaje = Double.parseDouble(scanner.nextLine());
                            invoker.addCommand(new DescuentoCategoriaCommand(categoria, porcentaje));
                            invoker.ejecutarComandos(lista.get(idx));
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    }

                    case 7 -> {
                        salir = true;
                        System.out.println("👋¡Gracias por usar la Tienda de Ropa!");
                    }

                    default -> System.out.println("Opción inválida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida, ingrese un número.");
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        }
        scanner.close();
    }
}

