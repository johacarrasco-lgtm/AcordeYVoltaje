package cl.poo.acordeyvoltaje.repository;

import cl.poo.acordeyvoltaje.dao.ClienteDao;
import cl.poo.acordeyvoltaje.dao.MySqlClienteDao;
import cl.poo.acordeyvoltaje.model.Cliente;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepository {

    private final ClienteDao clienteDao = new MySqlClienteDao();
    private final List<Cliente> clientes = new ArrayList<>();

    public void cargar() throws SQLException {
        clientes.clear();
        clientes.addAll(clienteDao.listar());
    }

    public void agregar(Cliente cliente) throws SQLException {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo.");
        }
        validarRutUnico(cliente.getRut(), null);

        clienteDao.insertar(cliente);
        clientes.add(cliente);
    }

    public void eliminar(Cliente cliente) throws SQLException {
        if (cliente == null) {
            throw new IllegalArgumentException("Debe seleccionar un cliente para eliminar.");
        }
        clienteDao.eliminar(cliente);
        clientes.remove(cliente);
    }

    public List<Cliente> listar() throws SQLException {
        return clientes;
    }

    public void actualizar(Cliente clienteActual, Cliente clienteNuevo) throws SQLException {
        if (clienteActual == null || clienteNuevo == null) {
            throw new IllegalArgumentException("Debe indicar el cliente original y los nuevos datos.");
        }
        validarRutUnico(clienteNuevo.getRut(), clienteActual);

        clienteNuevo.setId(clienteActual.getId());
        clienteDao.actualizar(clienteNuevo);

        int indice = clientes.indexOf(clienteActual);
        if (indice >= 0) {
            clientes.set(indice, clienteNuevo);
        }
    }

    private void validarRutUnico(String rut, Cliente excluir) {
        for (Cliente c : clientes) {
            if (c != excluir && c.getRut().equalsIgnoreCase(rut)) {
                throw new IllegalArgumentException("Ya existe un cliente registrado con el RUT " + rut + ".");
            }
        }
    }
}