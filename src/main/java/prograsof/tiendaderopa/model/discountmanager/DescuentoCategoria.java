package prograsof.tiendaderopa.model.discountmanager;

// Aqui va la lógica del descuento y el Command lo ejecuta
public class DescuentoCategoria extends ProductoBase {
    // Atributo privado
    private String categoria;
    private double porcentaje;

    // Constructor + control de errores
    public DescuentoCategoria(Component componente, String categoria, double porcentaje) {
        super(componente);
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía");
        }
        if (porcentaje <= 0 || porcentaje >= 100) {
            throw new IllegalArgumentException("El porcentaje debe ser válido");
        }
        this.categoria = categoria;
        this.porcentaje = porcentaje;
    }

    // Obtener precio
    @Override
    public double getPrecio() {
        if (componente instanceof ProductoComponente productoC) {
            if (productoC.getCategoria().equalsIgnoreCase(categoria)) {
                DiscountManager dm = DiscountManager.getInstance();
                return Math.max(0, dm.aplicarDescuento(componente.getPrecio(), porcentaje));
            }
        }
        return componente.getPrecio();
    }
}
