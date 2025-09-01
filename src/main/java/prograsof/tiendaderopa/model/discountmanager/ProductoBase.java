package prograsof.tiendaderopa.model.discountmanager;

// Clase abstracta que implementa la interfaz de Componente, para poder usar "Decorator"
public abstract class ProductoBase implements Component {
    protected Component componente;

    public ProductoBase(Component componente) {
        if (componente == null) {
            throw new IllegalArgumentException("El componente no puede ser nulo");
        }
        this.componente = componente;
    }

    @Override
    public String getDescripcion() {
        return componente.getDescripcion();
    }
}
