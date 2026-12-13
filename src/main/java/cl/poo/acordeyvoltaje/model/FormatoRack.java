package cl.poo.acordeyvoltaje.model;

public enum FormatoRack {
    EURORACK("Eurorack"),
    SEMI_MODULAR("Smeni-modular"),
    DESKTOP("Desktop");

    private final String etiqueta;

    FormatoRack(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
