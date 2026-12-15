package cl.poo.acordeyvoltaje.repository;

import cl.poo.acordeyvoltaje.dao.InstrumentoDao;
import cl.poo.acordeyvoltaje.dao.MySqlGuitarraDao;
import cl.poo.acordeyvoltaje.dao.MySqlSintetizadorModularDao;
import cl.poo.acordeyvoltaje.model.Guitarra;
import cl.poo.acordeyvoltaje.model.Instrumento;
import cl.poo.acordeyvoltaje.model.SintetizadorModular;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InstrumentoRepository {

    private final InstrumentoDao<Guitarra> guitarraDao = new MySqlGuitarraDao();
    private final InstrumentoDao<SintetizadorModular> sintetizadorDao = new MySqlSintetizadorModularDao();

    private final List<Instrumento> instrumentos = new ArrayList<>();

    public void cargar() throws SQLException {
        instrumentos.clear();
        instrumentos.addAll(guitarraDao.listar());
        instrumentos.addAll(sintetizadorDao.listar());
    }

    public void agregar(Instrumento instrumento) throws SQLException {
        if (instrumento == null) {
            throw new IllegalArgumentException("El instrumento no puede ser nulo.");
        }
        validarCodigoUnico(instrumento.getCodigo(), null);

        if (instrumento instanceof Guitarra g) {
            guitarraDao.insertar(g);
        } else if (instrumento instanceof SintetizadorModular s) {
            sintetizadorDao.insertar(s);
        }

        instrumentos.add(instrumento);
    }

    public void eliminar(Instrumento instrumento) throws SQLException {
        if (instrumento == null) {
            throw new IllegalArgumentException("Debe seleccionar un instrumento para eliminar.");
        }

        if (instrumento instanceof Guitarra g) {
            guitarraDao.eliminar(g);
        } else if (instrumento instanceof SintetizadorModular s) {
            sintetizadorDao.eliminar(s);
        }

        instrumentos.remove(instrumento);
    }

    public List<Instrumento> listar() throws SQLException {
        return instrumentos;
    }

    public void actualizar(Instrumento instrumentoActual, Instrumento instrumentoNuevo) throws SQLException {
        if (instrumentoActual == null || instrumentoNuevo == null) {
            throw new IllegalArgumentException("Debe indicar el instrumento original y los nuevos datos.");
        }
        if (instrumentoActual.getClass() != instrumentoNuevo.getClass()) {
            throw new IllegalArgumentException("Tipo: no se puede cambiar el tipo de instrumento.");
        }
        validarCodigoUnico(instrumentoNuevo.getCodigo(), instrumentoActual);

        instrumentoNuevo.setId(instrumentoActual.getId());

        if (instrumentoNuevo instanceof Guitarra g) {
            guitarraDao.actualizar(g);
        } else if (instrumentoNuevo instanceof SintetizadorModular s) {
            sintetizadorDao.actualizar(s);
        }

        int indice = instrumentos.indexOf(instrumentoActual);
        if (indice >= 0) {
            instrumentos.set(indice, instrumentoNuevo);
        }
    }

    private void validarCodigoUnico(String codigo, Instrumento excluir) {
        for (Instrumento inst : instrumentos) {
            if (inst != excluir && inst.getCodigo().equalsIgnoreCase(codigo)) {
                throw new IllegalArgumentException("Ya existe un instrumento registrado con el código " + codigo + ".");
            }
        }
    }
}