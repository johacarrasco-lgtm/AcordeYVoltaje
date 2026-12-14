package cl.poo.acordeyvoltaje.dao;

import cl.poo.acordeyvoltaje.model.Cliente;
import cl.poo.acordeyvoltaje.model.EstadoInstrumento;
import cl.poo.acordeyvoltaje.model.Guitarra;
import cl.poo.acordeyvoltaje.model.TipoCuerpo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MySqlGuitarraDao implements InstrumentoDao<Guitarra> {
    private static final String SQL_LISTAR =
            "SELECT g.id, g.codigo, g.marca, g.modelo, g.anio_fabricacion, g.estado, "
                    + "g.garantia_activa, g.cantidad_cuerdas, g.tipo_cuerpo, "
                    + "c.id AS cliente_id, c.rut, c.nombre_completo, c.telefono "
                    + "FROM guitarra g "
                    + "INNER JOIN cliente c ON g.cliente_id = c.id "
                    + "ORDER BY g.id";
    private static final String SQL_INSERTAR =
            "INSERT INTO guitarra (codigo, marca, modelo, anio_fabricacion, estado, "
                    + "cliente_id, garantia_activa, cantidad_cuerdas, tipo_cuerpo) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_ACTUALIZAR =
            "UPDATE guitarra SET marca = ?, modelo = ?, anio_fabricacion = ?, estado = ?, "
                    + "cliente_id = ?, garantia_activa = ?, cantidad_cuerdas = ?, tipo_cuerpo = ? "
                    + "WHERE id = ?";
    private static final String SQL_ELIMINAR =
            "DELETE FROM guitarra WHERE id = ?";
    @Override
    public List<Guitarra> listar() throws SQLException {
        List<Guitarra> guitarras = new ArrayList<>();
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
                Guitarra guitarra = new Guitarra(
                        rs.getInt("id"),
                        rs.getString("codigo"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("anio_fabricacion"),
                        EstadoInstrumento.valueOf(rs.getString("estado")),
                        cliente,
                        rs.getBoolean("garantia_activa"),
                        rs.getInt("cantidad_cuerdas"),
                        TipoCuerpo.valueOf(rs.getString("tipo_cuerpo"))
                );
                guitarras.add(guitarra);
            }
        }
        return guitarras;
    }
    @Override
    public void insertar(Guitarra guitarra) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, guitarra.getCodigo());
            ps.setString(2, guitarra.getMarca());
            ps.setString(3, guitarra.getModelo());
            ps.setInt(4, guitarra.getAnioFabricacion());
            ps.setString(5, guitarra.getEstado().name());
            ps.setInt(6, guitarra.getCliente().getId());
            ps.setBoolean(7, guitarra.tieneGarantia());
            ps.setInt(8, guitarra.getCantidadCuerdas());
            ps.setString(9, guitarra.getTipoCuerpo().name());
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    guitarra.setId(claves.getInt(1));
                }
            }
        }
    }
    @Override
    public void actualizar(Guitarra guitarra) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)) {
            ps.setString(1, guitarra.getMarca());
            ps.setString(2, guitarra.getModelo());
            ps.setInt(3, guitarra.getAnioFabricacion());
            ps.setString(4, guitarra.getEstado().name());
            ps.setInt(5, guitarra.getCliente().getId());
            ps.setBoolean(6, guitarra.tieneGarantia());
            ps.setInt(7, guitarra.getCantidadCuerdas());
            ps.setString(8, guitarra.getTipoCuerpo().name());
            ps.setInt(9, guitarra.getId());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No existe una guitarra con ID: " + guitarra.getId() + ".");
            }
        }
    }
    @Override
    public void eliminar(Guitarra guitarra) throws SQLException {
        try (Connection con = ConexionBD.obtener();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)) {
            ps.setInt(1, guitarra.getId());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new SQLException("No existe una guitarra con ID: " + guitarra.getId() + ".");
            }
        }
    }
}
