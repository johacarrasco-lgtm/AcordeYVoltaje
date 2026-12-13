package cl.poo.acordeyvoltaje.model;

public enum TipoCuerpo {
    ACUSTICA("Acústica"),
    ELECTRICA("Eléctrica"),
    ELECTROACUSTICA("Electroacústica");

    private final String etiqueta;

    TipoCuerpo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }

}
