package cl.poo.acordeyvoltaje.model;

public abstract class Instrumento implements Garantizable{
    private int id;
    private final String codigo; // Inmutable una vez creado (C5)
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private EstadoInstrumento estado;
    private Cliente cliente;
    private boolean garantiaActiva;

    public Instrumento(String codigo, String marca, String modelo, int anioFabricacion, Cliente cliente) {
        if (codigo == null || !codigo.trim().matches("^INS-\\d{4}$")) {
            throw new IllegalArgumentException("El código debe respetar el formato INS-0000 (ej. INS-1001).");
        }
        this.codigo = codigo.trim();
        setMarca(marca);
        setModelo(modelo);
        setAnioFabricacion(anioFabricacion);
        setCliente(cliente);
        this.estado = EstadoInstrumento.RESERVADO; // Primer estado obligatorio (C6)
        this.garantiaActiva = false;
    }

    public Instrumento(int id, String codigo, String marca, String modelo, int anioFabricacion,
                       EstadoInstrumento estado, Cliente cliente, boolean garantiaActiva) {
        this(codigo, marca, modelo, anioFabricacion, cliente);
        this.id = id;
        setEstado(estado);
        this.garantiaActiva = garantiaActiva;
    }

    public abstract int calcularPrecioVenta();

    public abstract String getTipo();

    @Override
    public void activarGarantia(boolean activa) {
        if (activa && this.estado == EstadoInstrumento.ENTREGADO) {
            throw new IllegalStateException("No se puede activar garantía extendida a un instrumento ya entregado.");
        }
        this.garantiaActiva = activa;
    }

    @Override
    public boolean tieneGarantia() {
        return garantiaActiva;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigo() { return codigo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca del instrumento es obligatoria.");
        }
        this.marca = marca.trim();
    }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("El modelo del instrumento es obligatorio.");
        }
        this.modelo = modelo.trim();
    }

    public int getAnioFabricacion() { return anioFabricacion; }
    public void setAnioFabricacion(int anioFabricacion) {
        if (anioFabricacion < 2000 || anioFabricacion > 2026) {
            throw new IllegalArgumentException("El año de fabricación debe estar entre 2000 y 2026.");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public EstadoInstrumento getEstado() { return estado; }
    public void setEstado(EstadoInstrumento estado) {
        if (estado == null) {
            throw new IllegalArgumentException("Debe seleccionar un estado válido.");
        }
        this.estado = estado;
    }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Todo instrumento debe estar asociado a un cliente.");
        }
        this.cliente = cliente;
    }
}
