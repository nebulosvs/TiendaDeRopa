package prograsof.tiendaderopa.model;

public class Usuario {
    
    // Atributos
    private int id;
    private String nombre;
    private String tipoCliente; // Ej: "Normal", "VIP"

    // Constructor + Control de errores
    public Usuario(int id, String nombre, String tipoCliente) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.id = id;
        this.nombre = nombre;
        this.tipoCliente = tipoCliente != null ? tipoCliente : "Normal";
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    // Para mostrar los datos
    @Override
    public String toString() {
        return "Usuario: " + nombre + " (Tipo: " + tipoCliente + ")";
    }
}
