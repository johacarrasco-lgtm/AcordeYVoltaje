package cl.poo.acordeyvoltaje.model;

public class SintetizadorModular extends Instrumento {
    public static final String TIPO = "Sintetizador Modular";
    private static final int PRECIO_BASE = 250000;
    private static final int VALOR_POR_MODULO = 25000;

    private int cantidadModulos;
    private FormatoRack formatoRack;

    public SintetizadorModular(String codigo, String marca, String modelo, int anioFabricacion, Cliente cliente,
                               int cantidadModulos, FormatoRack formatoRack) {
        super(codigo, marca, modelo, anioFabricacion, cliente);
        setCantidadModulos(cantidadModulos);
        setFormatoRack(formatoRack);
    }

    public SintetizadorModular(int id, String codigo,  String marca, String modelo, int anioFabricacion, EstadoInstrumento estado, Cliente cliente, boolean garantiaActiva, int cantidadModulos, FormatoRack formatoRack) {
        super(id, codigo, marca, modelo, anioFabricacion, estado, cliente, garantiaActiva);
        setCantidadModulos(cantidadModulos);
        setFormatoRack(formatoRack);
    }

    @Override
    public int calcularPrecioVenta() {
        return PRECIO_BASE + (cantidadModulos * VALOR_POR_MODULO);
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    public int getCantidadModulos() {
        return cantidadModulos;
    }

    public void setCantidadModulos(int cantidadModulos) {
        if (cantidadModulos < 1 || cantidadModulos > 16) {
            throw new IllegalArgumentException("La cantidad de módulos debe estar entre 1 y 16.");
        }
        this.cantidadModulos = cantidadModulos;
    }

    public FormatoRack getFormatoRack() {
        return formatoRack;
    }

    public void setFormatoRack(FormatoRack formatoRack) {
        if (formatoRack == null) {
            throw new IllegalArgumentException("Debe seleccionar un formato de rack válido.");
        }
        this.formatoRack = formatoRack;
    }

}
