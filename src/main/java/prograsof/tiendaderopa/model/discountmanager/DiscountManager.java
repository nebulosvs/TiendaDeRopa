package prograsof.tiendaderopa.model.discountmanager;

// Clase donde va el singleton
public class DiscountManager {
    // instancia privada
    private static DiscountManager instance;
    private DiscountManager() { }

    // métodos públicos
    public static DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance;
    }

    public double aplicarDescuento(double precio, double porcentaje) {
        if (precio < 0) return 0;
        return precio - (precio * porcentaje / 100);
    }
}
