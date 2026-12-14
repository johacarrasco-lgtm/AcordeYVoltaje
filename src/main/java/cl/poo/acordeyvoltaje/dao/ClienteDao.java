package cl.poo.acordeyvoltaje.dao;

import cl.poo.acordeyvoltaje.model.Cliente;

import java.sql.SQLException;
import java.util.List;

public interface ClienteDao {
    List<Cliente> listar() throws SQLException;

    void insertar(Cliente cliente) throws SQLException;

    void actualizar(Cliente cliente) throws SQLException;

    void eliminar(Cliente cliente) throws SQLException;
}
