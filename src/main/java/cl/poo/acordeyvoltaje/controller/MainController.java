

package cl.poo.acordeyvoltaje.controller;

import cl.poo.acordeyvoltaje.model.Cliente;
import cl.poo.acordeyvoltaje.model.EstadoInstrumento;
import cl.poo.acordeyvoltaje.model.FormatoRack;
import cl.poo.acordeyvoltaje.model.Guitarra;
import cl.poo.acordeyvoltaje.model.Instrumento;
import cl.poo.acordeyvoltaje.model.SintetizadorModular;
import cl.poo.acordeyvoltaje.model.TipoCuerpo;
import cl.poo.acordeyvoltaje.repository.ClienteRepository;
import cl.poo.acordeyvoltaje.repository.InstrumentoRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;

public class MainController {

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAnio;
    @FXML private ComboBox<EstadoInstrumento> cbEstado;
    @FXML private ComboBox<Cliente> cbCliente;
    @FXML private CheckBox chkGarantia;

    @FXML private VBox panelGuitarra;
    @FXML private TextField txtCuerdas;
    @FXML private ComboBox<TipoCuerpo> cbTipoCuerpo;

    @FXML private VBox panelSintetizador;
    @FXML private TextField txtModulos;
    @FXML private ComboBox<FormatoRack> cbFormatoRack;

    @FXML private TextField txtBuscar;
    @FXML private Label lblResumen;
    @FXML private TableView<Instrumento> tablaInstrumentos;
    @FXML private TableColumn<Instrumento, String> colCodigo;
    @FXML private TableColumn<Instrumento, String> colTipo;
    @FXML private TableColumn<Instrumento, String> colMarcaModelo;
    @FXML private TableColumn<Instrumento, Integer> colAnio;
    @FXML private TableColumn<Instrumento, String> colCliente;
    @FXML private TableColumn<Instrumento, String> colEstado;
    @FXML private TableColumn<Instrumento, String> colPrecio;
    @FXML private Label lblMensaje;

    private final InstrumentoRepository instrumentoRepository = new InstrumentoRepository();
    private final ClienteRepository clienteRepository = new ClienteRepository();

    private final ObservableList<Instrumento> datos = FXCollections.observableArrayList();
    private final ObservableList<Cliente> clientesObservable = FXCollections.observableArrayList();
    private FilteredList<Instrumento> datosFiltrados;

    private final NumberFormat pesos = NumberFormat.getCurrencyInstance(Locale.of("es", "CL"));

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll(Guitarra.TIPO, SintetizadorModular.TIPO);
        cbEstado.getItems().setAll(EstadoInstrumento.values());
        cbEstado.setValue(EstadoInstrumento.RESERVADO);
        cbTipoCuerpo.getItems().setAll(TipoCuerpo.values());
        cbFormatoRack.getItems().setAll(FormatoRack.values());
        cbCliente.setItems(clientesObservable);
        onCambiarTipo();

        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colMarcaModelo.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getMarca() + " " + c.getValue().getModelo()));
        colAnio.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getAnioFabricacion()));
        colCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().toString()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado().toString()));
        colPrecio.setCellValueFactory(c -> new SimpleStringProperty(
                pesos.format(c.getValue().calcularPrecioVenta())));

        datosFiltrados = new FilteredList<>(datos, inst -> true);
        txtBuscar.textProperty().addListener((obs, anterior, texto) -> {
            String filtro = (texto == null) ? "" : texto.trim().toLowerCase();
            datosFiltrados.setPredicate(inst -> {
                if (filtro.isEmpty()) {
                    return true;
                }
                return inst.getCodigo().toLowerCase().contains(filtro)
                        || inst.getTipo().toLowerCase().contains(filtro)
                        || inst.getMarca().toLowerCase().contains(filtro)
                        || inst.getModelo().toLowerCase().contains(filtro)
                        || inst.getEstado().toString().toLowerCase().contains(filtro)
                        || inst.getCliente().toString().toLowerCase().contains(filtro);
            });
            actualizarResumen();
        });
        tablaInstrumentos.setItems(datosFiltrados);

        tablaInstrumentos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                cargarEnFormulario(actual);
            }
        });

        try {
            clienteRepository.cargar();
            clientesObservable.setAll(clienteRepository.listar());

            instrumentoRepository.cargar();
            datos.setAll(instrumentoRepository.listar());
            actualizarResumen();
        } catch (SQLException e) {
            mostrarMensaje("Error al leer la base de datos: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onCambiarTipo() {
        String tipo = cbTipo.getValue();
        panelGuitarra.setDisable(!Guitarra.TIPO.equals(tipo));
        panelSintetizador.setDisable(!SintetizadorModular.TIPO.equals(tipo));
    }

    @FXML
    private void onNuevoCliente() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/cl/poo/acordeyvoltaje/cliente-view.fxml"));
            Parent root = loader.load();

            ClienteController controllerSecundario = loader.getController();
            controllerSecundario.setClienteRepository(clienteRepository);

            Stage modal = new Stage();
            modal.setTitle("Nuevo Cliente — Acorde & Voltaje");
            modal.initModality(Modality.APPLICATION_MODAL);
            modal.initOwner(tablaInstrumentos.getScene().getWindow());
            modal.setScene(new Scene(root));
            modal.setResizable(false);
            modal.showAndWait();

            Cliente creado = controllerSecundario.getClienteCreado();
            if (creado != null) {
                clientesObservable.setAll(clienteRepository.listar());
                cbCliente.setValue(creado);
                mostrarMensaje("Cliente " + creado + " registrado y seleccionado.", false);
            }
        } catch (IOException | SQLException e) {
            mostrarMensaje("No se pudo abrir la ventana de clientes: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onRegistrar() {
        try {
            Instrumento nuevo = crearInstrumento();
            instrumentoRepository.agregar(nuevo);
            datos.add(nuevo);
            actualizarResumen();
            limpiarFormulario();
            mostrarMensaje("Instrumento " + nuevo.getCodigo() + " (" + nuevo.getTipo() + ") registrado correctamente.", false);
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (SQLException e) {
            mostrarMensaje("Error al guardar en la base de datos: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onActualizar() {
        Instrumento seleccionado = tablaInstrumentos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Debe seleccionar un instrumento de la tabla para actualizarlo.", true);
            return;
        }
        try {
            Instrumento actualizado = crearInstrumento();
            instrumentoRepository.actualizar(seleccionado, actualizado);
            datos.set(datos.indexOf(seleccionado), actualizado);
            actualizarResumen();
            limpiarFormulario();
            mostrarMensaje("Instrumento " + actualizado.getCodigo() + " actualizado correctamente.", false);
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (SQLException e) {
            mostrarMensaje("Error al actualizar en la base de datos: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onEliminar() {
        Instrumento seleccionado = tablaInstrumentos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Debe seleccionar un instrumento de la tabla para eliminarlo.", true);
            return;
        }
        try {
            instrumentoRepository.eliminar(seleccionado);
            datos.remove(seleccionado);
            actualizarResumen();
            limpiarFormulario();
            mostrarMensaje("Instrumento " + seleccionado.getCodigo() + " eliminado correctamente.", false);
        } catch (SQLException e) {
            mostrarMensaje("Error al eliminar en la base de datos: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onLimpiar() {
        limpiarFormulario();
        lblMensaje.setText("");
    }

    private Instrumento crearInstrumento() {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo: debe seleccionar Guitarra o Sintetizador Modular.");
        }

        String codigo = txtCodigo.getText();
        String marca = txtMarca.getText();
        String modelo = txtModelo.getText();
        int anio = entero(txtAnio, "Año de fabricación: debe ser un número entero entre 2000 y 2026.");
        Cliente cliente = cbCliente.getValue();
        EstadoInstrumento estado = cbEstado.getValue();

        Instrumento instrumento;
        if (Guitarra.TIPO.equals(tipo)) {
            int cuerdas = entero(txtCuerdas, "Cantidad de cuerdas: debe ser un número entero entre 6 y 12.");
            TipoCuerpo tipoCuerpo = cbTipoCuerpo.getValue();
            instrumento = new Guitarra(codigo, marca, modelo, anio, cliente, cuerdas, tipoCuerpo);
        } else {
            int modulos = entero(txtModulos, "Cantidad de módulos: debe ser un número entero entre 1 y 16.");
            FormatoRack formatoRack = cbFormatoRack.getValue();
            instrumento = new SintetizadorModular(codigo, marca, modelo, anio, cliente, modulos, formatoRack);
        }

        instrumento.setEstado(estado);
        instrumento.activarGarantia(chkGarantia.isSelected());
        return instrumento;
    }

    private void cargarEnFormulario(Instrumento inst) {
        cbTipo.setValue(inst.getTipo());
        cbTipo.setDisable(true);
        txtCodigo.setText(inst.getCodigo());
        txtCodigo.setDisable(true);
        txtMarca.setText(inst.getMarca());
        txtModelo.setText(inst.getModelo());
        txtAnio.setText(String.valueOf(inst.getAnioFabricacion()));
        cbEstado.setValue(inst.getEstado());
        chkGarantia.setSelected(inst.tieneGarantia());

        for (Cliente c : clientesObservable) {
            if (c.getId() == inst.getCliente().getId()) {
                cbCliente.setValue(c);
                break;
            }
        }

        txtCuerdas.clear();
        cbTipoCuerpo.setValue(null);
        txtModulos.clear();
        cbFormatoRack.setValue(null);

        if (inst instanceof Guitarra g) {
            txtCuerdas.setText(String.valueOf(g.getCantidadCuerdas()));
            cbTipoCuerpo.setValue(g.getTipoCuerpo());
        } else if (inst instanceof SintetizadorModular s) {
            txtModulos.setText(String.valueOf(s.getCantidadModulos()));
            cbFormatoRack.setValue(s.getFormatoRack());
        }
        onCambiarTipo();
    }

    private void limpiarFormulario() {
        tablaInstrumentos.getSelectionModel().clearSelection();
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        txtCodigo.setDisable(false);
        txtCodigo.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtAnio.clear();
        cbEstado.setValue(EstadoInstrumento.RESERVADO);
        cbCliente.setValue(null);
        chkGarantia.setSelected(false);
        txtCuerdas.clear();
        cbTipoCuerpo.setValue(null);
        txtModulos.clear();
        cbFormatoRack.setValue(null);
        onCambiarTipo();
    }

    private void actualizarResumen() {
        int total = datosFiltrados.size();
        int sumaTotal = 0;
        for (Instrumento inst : datosFiltrados) {
            sumaTotal += inst.calcularPrecioVenta();
        }
        lblResumen.setText("Mostrando: " + total + " instrumentos | Total: " + pesos.format(sumaTotal));
    }

    private int entero(TextField campo, String mensajeError) {
        try {
            return Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        lblMensaje.setStyle(esError
                ? "-fx-text-fill: red; -fx-font-weight: bold;"
                : "-fx-text-fill: green; -fx-font-weight: bold;");
    }
}
