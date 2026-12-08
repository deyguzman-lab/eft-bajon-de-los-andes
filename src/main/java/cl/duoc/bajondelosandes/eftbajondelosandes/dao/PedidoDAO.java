package cl.duoc.bajondelosandes.eftbajondelosandes.dao;

import cl.duoc.bajondelosandes.eftbajondelosandes.exception.PersistenciaException;
import cl.duoc.bajondelosandes.eftbajondelosandes.model.Pedido;
import java.util.List;

public interface PedidoDAO {
    void insertar(Pedido pedido) throws PersistenciaException;
    void actualizar(Pedido pedido) throws PersistenciaException;
    void eliminar(String codigoPedido) throws PersistenciaException;
    Pedido buscarPorCodigo(String codigoPedido) throws PersistenciaException;
    List<Pedido> listarTodos() throws PersistenciaException;
    int contarPorCliente(String rutCliente) throws PersistenciaException;
    int contarActivosPorTipo(String tipoPedido) throws PersistenciaException;
}
