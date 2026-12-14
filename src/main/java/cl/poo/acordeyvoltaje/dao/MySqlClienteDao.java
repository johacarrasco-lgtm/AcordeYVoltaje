package cl.poo.acordeyvoltaje.dao;

import cl.poo.acordeyvoltaje.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
public class MySqlClienteDao implements ClienteDao {

    private static final String SQL_LISTAR =
            "SELECT id, rut, nombre_completo, telefono FROM cliente ORDER BY id";

    private static final String SQL_INSERTAR =
            "INSERT INTO cliente (rut, nombre_completo, telefono) VALUES (?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE cliente SET rut = ?, nombre_completo = ?, telefono = ? WHERE id = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM cliente WHERE id = ?";

    @Override
    public List<Cliente> listar() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getInt("id"),
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")
                );
                clientes.add(cliente);
            }
        }
        return clientes;
    }
    @Override
    public void insertar(Cliente cliente) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombreCompleto());
            ps.setString(3, cliente.getTelefono());
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    cliente.setId(claves.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizar(Cliente cliente) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)) {
            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombreCompleto());
            ps.setString(3, cliente.getTelefono());
            ps.setInt(4, cliente.getId());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No existe un cliente con ID: " + cliente.getId() + ".");
            }
        }
    }

    @Override
    public void eliminar(Cliente cliente) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)) {
            ps.setInt(1, cliente.getId());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No existe un cliente con ID: " + cliente.getId() + ".");
            }
        }
    }

}