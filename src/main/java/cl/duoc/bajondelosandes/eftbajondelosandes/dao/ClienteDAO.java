package cl.duoc.bajondelosandes.eftbajondelosandes.dao;

import cl.duoc.bajondelosandes.eftbajondelosandes.exception.PersistenciaException;
import cl.duoc.bajondelosandes.eftbajondelosandes.model.Cliente;
import java.util.List;

public interface ClienteDAO {
    void guardarOActualizar(Cliente cliente) throws PersistenciaException;
    Cliente buscarPorRut(String rut) throws PersistenciaException;
    List<Cliente> listarTodos() throws PersistenciaException;
}
