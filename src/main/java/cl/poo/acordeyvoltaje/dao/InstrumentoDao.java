package cl.poo.acordeyvoltaje.dao;

import java.sql.SQLException;
import java.util.List;

public interface InstrumentoDao<T> {
    List<T> listar() throws SQLException;
    void insertar(T instrumento) throws SQLException;
    void actualizar(T instrumento) throws SQLException;
    void eliminar(T instrumento) throws SQLException;
}
