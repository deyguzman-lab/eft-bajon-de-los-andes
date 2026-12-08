package cl.duoc.bajondelosandes.eftbajondelosandes.repository;

import cl.duoc.bajondelosandes.eftbajondelosandes.dao.*;
import cl.duoc.bajondelosandes.eftbajondelosandes.exception.PersistenciaException;
import cl.duoc.bajondelosandes.eftbajondelosandes.exception.ValidacionException;
import cl.duoc.bajondelosandes.eftbajondelosandes.model.Cliente;
import cl.duoc.bajondelosandes.eftbajondelosandes.model.Pedido;

import java.util.List;

public class PedidoRepository {
    private final PedidoDAO pedidoDAO;
    private final ClienteDAO clienteDAO;

    public PedidoRepository() {
        this.pedidoDAO = new PedidoDAOImpl();
        this.clienteDAO = new ClienteDAOImpl();
    }

    public List<Pedido> obtenerTodosLosPedidos() throws PersistenciaException {
        return pedidoDAO.listarTodos();
    }

    public List<Cliente> obtenerTodosLosClientes() throws PersistenciaException {
        return clienteDAO.listarTodos();
    }

    public void registrarPedido(Pedido nuevoPedido) throws ValidacionException, PersistenciaException {
        if (pedidoDAO.buscarPorCodigo(nuevoPedido.getCodigoPedido()) != null) {
            throw new ValidacionException("Ya existe un pedido con el código " + nuevoPedido.getCodigoPedido() + ".");
        }
        clienteDAO.guardarOActualizar(nuevoPedido.getCliente());
        pedidoDAO.insertar(nuevoPedido);
    }

    public void actualizarPedido(Pedido pedidoEditado) throws ValidacionException, PersistenciaException {
        if (pedidoDAO.buscarPorCodigo(pedidoEditado.getCodigoPedido()) == null) {
            throw new ValidacionException("El pedido que intenta editar no existe en la base de datos.");
        }
        clienteDAO.guardarOActualizar(pedidoEditado.getCliente());
        pedidoDAO.actualizar(pedidoEditado);
    }

    public void eliminarPedido(String codigoPedido) throws PersistenciaException {
        pedidoDAO.eliminar(codigoPedido);
    }
}
