package cl.poo.acordeyvoltaje.dao;

import cl.poo.acordeyvoltaje.model.Cliente;
import cl.poo.acordeyvoltaje.model.EstadoInstrumento;
import cl.poo.acordeyvoltaje.model.FormatoRack;
import cl.poo.acordeyvoltaje.model.SintetizadorModular;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MySqlSintetizadorModularDao implements InstrumentoDao<SintetizadorModular> {

    private static final String SQL_LISTAR =
            "SELECT s.id, s.codigo, s.marca, s.modelo, s.anio_fabricacion, s.estado, "
                    + "s.garantia_activa, s.cantidad_modulos, s.formato_rack, "
                    + "c.id AS cliente_id, c.rut, c.nombre_completo, c.telefono "
                    + "FROM sintetizador_modular s "
                    + "INNER JOIN cliente c ON s.cliente_id = c.id "
                    + "ORDER BY s.id";

    private static final String SQL_INSERTAR =
            "INSERT INTO sintetizador_modular (codigo, marca, modelo, anio_fabricacion, estado, "
                    + "cliente_id, garantia_activa, cantidad_modulos, formato_rack) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE sintetizador_modular SET marca = ?, modelo = ?, anio_fabricacion = ?, estado = ?, "
                    + "cliente_id = ?, garantia_activa = ?, cantidad_modulos = ?, formato_rack = ? "
                    + "WHERE id = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM sintetizador_modular WHERE id = ?";

    @Override
    public List<SintetizadorModular> listar() throws SQLException {
        List<SintetizadorModular> sintetizadores = new ArrayList<>();
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getInt("cliente_id"),
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")
                );
                SintetizadorModular sinte = new SintetizadorModular(
                        rs.getInt("id"),
                        rs.getString("codigo"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("anio_fabricacion"),
                        EstadoInstrumento.valueOf(rs.getString("estado")),
                        cliente,
                        rs.getBoolean("garantia_activa"),
                        rs.getInt("cantidad_modulos"),
                        FormatoRack.valueOf(rs.getString("formato_rack"))
                );
                sintetizadores.add(sinte);
            }
        }
        return sintetizadores;
    }

    @Override
    public void insertar(SintetizadorModular sinte) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, sinte.getCodigo());
            ps.setString(2, sinte.getMarca());
            ps.setString(3, sinte.getModelo());
            ps.setInt(4, sinte.getAnioFabricacion());
            ps.setString(5, sinte.getEstado().name());
            ps.setInt(6, sinte.getCliente().getId());
            ps.setBoolean(7, sinte.tieneGarantia());
            ps.setInt(8, sinte.getCantidadModulos());
            ps.setString(9, sinte.getFormatoRack().name());
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    sinte.setId(claves.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizar(SintetizadorModular sinte) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)) {
            ps.setString(1, sinte.getMarca());
            ps.setString(2, sinte.getModelo());
            ps.setInt(3, sinte.getAnioFabricacion());
            ps.setString(4, sinte.getEstado().name());
            ps.setInt(5, sinte.getCliente().getId());
            ps.setBoolean(6, sinte.tieneGarantia());
            ps.setInt(7, sinte.getCantidadModulos());
            ps.setString(8, sinte.getFormatoRack().name());
            ps.setInt(9, sinte.getId());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No existe un sintetizador con ID: " + sinte.getId() + ".");
            }
        }
    }

    @Override
    public void eliminar(SintetizadorModular sinte) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)) {
            ps.setInt(1, sinte.getId());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No existe un sintetizador con ID: " + sinte.getId() + ".");
            }
        }
    }
}