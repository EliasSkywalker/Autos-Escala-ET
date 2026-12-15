package cl.duoc.et.demo.repository;

import Model.AutoEscala;
import Model.Coleccionista;
import cl.duoc.et.demo.dao.AutoDAO;
import cl.duoc.et.demo.dao.ColeccionistaDAO;
import java.util.List;

public class InventarioRepository {

    private final ColeccionistaDAO coleccionistaDAO;
    private final AutoDAO autoDAO;

    public InventarioRepository(ColeccionistaDAO coleccionistaDAO, AutoDAO autoDAO) {
        this.coleccionistaDAO = coleccionistaDAO;
        this.autoDAO = autoDAO;
    }

    public boolean registrarAuto(AutoEscala auto) {
        return autoDAO.guardar(auto);
    }

    public AutoEscala buscarAuto(String codigo) {
        return autoDAO.buscarPorCodigo(codigo);
    }

    public List<AutoEscala> listarAutos() {
        return autoDAO.listarTodos();
    }

    public boolean registrarColeccionista(Coleccionista coleccionista) {
        return coleccionistaDAO.guardar(coleccionista);
    }

    public List<Coleccionista> listarColeccionistas() {
        return coleccionistaDAO.listarTodos();
    }
}