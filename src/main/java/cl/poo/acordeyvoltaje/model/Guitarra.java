package cl.poo.acordeyvoltaje.model;

public class Guitarra extends Instrumento {
    public static final String TIPO = "Guitarra";
    private static final int PRECIO_BASE = 180000;
    private static final int RECARGO_MAS_SEIS_CUERDAS = 40000;

    private int cantidadCuerdas;
    private TipoCuerpo tipoCuerpo;

    public Guitarra(String codigo, String marca, String modelo, int anioFabricacion, Cliente cliente, int cantidadCuerdas, TipoCuerpo tipoCuerpo) {
        super(codigo, marca, modelo, anioFabricacion, cliente);
        setCantidadCuerdas(cantidadCuerdas);
        setTipoCuerpo(tipoCuerpo);
    }

    public Guitarra(int id, String codigo, String marca, String modelo, int anioFabricacion, EstadoInstrumento estado, Cliente cliente, boolean garantiaActiva, int cantidadCuerdas, TipoCuerpo tipoCuerpo) {
        super(id, codigo, marca, modelo, anioFabricacion, estado, cliente, garantiaActiva);
        setCantidadCuerdas(cantidadCuerdas);
        setTipoCuerpo(tipoCuerpo);
    }

    @Override
    public int calcularPrecioVenta() {
        int precio = PRECIO_BASE;
        if (cantidadCuerdas > 6) {
            precio += RECARGO_MAS_SEIS_CUERDAS;
        }
        return precio;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    public int getCantidadCuerdas() {
        return cantidadCuerdas;
    }

    public void setCantidadCuerdas(int cantidadCuerdas) {
        if (cantidadCuerdas < 6 || cantidadCuerdas > 12) {
            throw new IllegalArgumentException("La cantidad de cuerdas debe estar entre 6 y 12.");
        }
        this.cantidadCuerdas = cantidadCuerdas;
    }

    public TipoCuerpo getTipoCuerpo() {
        return tipoCuerpo;
    }

    public void setTipoCuerpo(TipoCuerpo tipoCuerpo) {
        if (tipoCuerpo == null) {
            throw new IllegalArgumentException("Debe seleccionar un tipo de cuerpo válido para la guitarra.");
        }
        this.tipoCuerpo = tipoCuerpo;
    }

}
