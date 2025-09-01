package prograsof.tiendaderopa.model.discountmanager;

// Aqui va la lógica del descuento y el Command lo ejecuta
public class DescuentoFijo extends ProductoBase {
    // Atributo privado
    private double porcentaje;

    // Constructor + control de errores
    public DescuentoFijo(Component componente, double porcentaje) {
        super(componente);
        if (porcentaje <= 0 || porcentaje >= 100) {
            throw new IllegalArgumentException("El porcentaje debe ser mayor que 0 y menor que 100");
        }
        this.porcentaje = porcentaje;
    }

    // Obtener precio
    @Override
    public double getPrecio() {
        DiscountManager dm = DiscountManager.getInstance();
        double precio = componente.getPrecio();
        return Math.max(0, dm.aplicarDescuento(precio, porcentaje));
    }
}
