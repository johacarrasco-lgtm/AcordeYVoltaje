package cl.poo.acordeyvoltaje.model;

public enum EstadoInstrumento {
    RESERVADO("Reservado."),
    PAGADO("Pagado."),
    EN_PREPARACION("En preparación."),
    ENTREGADO("Entregado.");

    private final String etiqueta;

    EstadoInstrumento(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
