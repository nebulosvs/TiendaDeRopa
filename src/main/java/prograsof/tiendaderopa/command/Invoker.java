package prograsof.tiendaderopa.command;

import java.util.ArrayList;
import java.util.List;
import prograsof.tiendaderopa.model.Producto;

public class Invoker {
    // Instancia
    private List<Command> comandos = new ArrayList<>();

    // Para añadir comandos
    public void addCommand(Command command) {
        if (command == null) {
            System.out.println("No se puede agregar un comando nulo.");
            return;
        }
        comandos.add(command);
    }

    // Para que funcione el comando
    // El control de errores permite que funcione siempre y cuando no sea nulo y haya comandos para ejecutar
    public void ejecutarComandos(Producto producto) {
        if (producto == null) {
            System.out.println("Producto nulo, no se aplicarán comandos.");
            return;
        }
        if (comandos.isEmpty()) {
            System.out.println("No hay comandos para ejecutar.");
            return;
        }
        for (Command c : comandos) {
            try {
                double nuevoPrecio = c.ejecutar(producto);
                System.out.println("💰 " + producto.getNombre() + " → Precio con descuento: $" + nuevoPrecio);
            } catch (Exception e) {
                System.out.println("Error al ejecutar comando: " + e.getMessage());
            }
        }
        comandos.clear();
    }
}

