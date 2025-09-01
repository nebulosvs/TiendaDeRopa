package prograsof.tiendaderopa.view;

import prograsof.tiendaderopa.model.discountmanager.Component;

public class DescuentoView {

    public void mostrarDescuento(Component componente) {
        if (componente == null) {
            System.out.println("No se aplicó ningún descuento.");
            return;
        }
        System.out.println("Descuento aplicado: " + componente.getDescripcion() +
                " → Precio final: $" + componente.getPrecio());
    }
}
