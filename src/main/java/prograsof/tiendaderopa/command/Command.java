package prograsof.tiendaderopa.command;

import prograsof.tiendaderopa.model.Producto;

// Interfaz para poder aplicar patron de diseño "Command"
// Solo contiene el metodo ejecutar de forma abstracta
public interface Command {
    double ejecutar(Producto producto);
}
