package cl.poo.acordeyvoltaje.controller;

import cl.poo.acordeyvoltaje.model.Cliente;
import cl.poo.acordeyvoltaje.repository.ClienteRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.SQLException;

public class ClienteController {

    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;
    @FXML private Label lblMensaje;

    private ClienteRepository clienteRepository;
    private Cliente clienteCreado;

    public void setClienteRepository(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente getClienteCreado() {
        return clienteCreado;
    }

    @FXML
    private void onGuardarCliente() {
        try {
            Cliente nuevo = new Cliente(
                    txtRut.getText(),
                    txtNombre.getText(),
                    txtTelefono.getText()
            );
            clienteRepository.agregar(nuevo);
            this.clienteCreado = nuevo;
            cerrarVentana();
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (SQLException e) {
            mostrarMensaje("Error al guardar el cliente en MySQL: " + e.getMessage(), true);
        }
    }

    @FXML
    private void onCancelar() {
        this.clienteCreado = null;
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtRut.getScene().getWindow();
        stage.close();
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        lblMensaje.setStyle(esError
                ? "-fx-text-fill: red; -fx-font-weight: bold;"
                : "-fx-text-fill: green; -fx-font-weight: bold;");
    }
}
