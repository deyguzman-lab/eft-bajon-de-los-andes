package cl.duoc.bajondelosandes.eftbajondelosandes.repository;

import cl.duoc.bajondelosandes.eftbajondelosandes.dao.ClienteDAO;
import cl.duoc.bajondelosandes.eftbajondelosandes.dao.PedidoDAO;
import cl.duoc.bajondelosandes.eftbajondelosandes.exception.PersistenciaException;
import cl.duoc.bajondelosandes.eftbajondelosandes.exception.ValidacionException;
import cl.duoc.bajondelosandes.eftbajondelosandes.model.Cliente;
import cl.duoc.bajondelosandes.eftbajondelosandes.model.Pedido;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PedidoRepository {
    private static final String ESTADO_INICIAL = Pedido.ESTADOS_VALIDOS.get(0);
    private static final String ESTADO_FINAL = Pedido.ESTADOS_VALIDOS.get(Pedido.ESTADOS_VALIDOS.size() - 1);

    private final PedidoDAO pedidoDAO;
    private final ClienteDAO clienteDAO;

    public PedidoRepository(PedidoDAO pedidoDAO, ClienteDAO clienteDAO) {
        this.pedidoDAO = pedidoDAO;
        this.clienteDAO = clienteDAO;
    }

    // Une los pedidos de un mismo cliente bajo un único objeto Cliente (relación 1 a muchos).
    public List<Pedido> obtenerTodosLosPedidos() throws PersistenciaException {
        List<Pedido> pedidos = pedidoDAO.listarTodos();
        Map<String, Cliente> clientes = new HashMap<>();
        try {
            for (Pedido pedido : pedidos) {
                Cliente cliente = clientes.computeIfAbsent(pedido.getCliente().getRut(), rut -> pedido.getCliente());
                pedido.setCliente(cliente);
                cliente.agregarPedido(pedido);
            }
        } catch (ValidacionException e) {
            throw new PersistenciaException("Datos inconsistentes al asociar pedidos con clientes.", e);
        }
        return pedidos;
    }

    public List<Cliente> obtenerTodosLosClientes() throws PersistenciaException {
        return clienteDAO.listarTodos();
    }

    public List<Pedido> buscar(String texto) throws PersistenciaException {
        return buscar(texto, "Todos");
    }

    public List<Pedido> buscar(String texto, String tipo) throws PersistenciaException {
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido pedido : pedidoDAO.listarTodos()) {
            if (pedido.coincideCon(texto, tipo)) {
                resultado.add(pedido);
            }
        }
        return resultado;
    }

    public void registrarPedido(Pedido nuevoPedido) throws ValidacionException, PersistenciaException {
        if (!ESTADO_INICIAL.equals(nuevoPedido.getEstado())) {
            throw new ValidacionException("Todo pedido nuevo debe registrarse en estado '" + ESTADO_INICIAL + "'.");
        }
        if (pedidoDAO.buscarPorCodigo(nuevoPedido.getCodigoPedido()) != null) {
            throw new ValidacionException("Ya existe un pedido con el código " + nuevoPedido.getCodigoPedido() + ".");
        }
        clienteDAO.guardarOActualizar(nuevoPedido.getCliente());
        pedidoDAO.insertar(nuevoPedido);
    }

    // Regla R1: el estado solo puede mantenerse o avanzar al siguiente; "Entregado" no se edita.
    public void actualizarPedido(Pedido pedidoEditado) throws ValidacionException, PersistenciaException {
        Pedido guardado = pedidoDAO.buscarPorCodigo(pedidoEditado.getCodigoPedido());
        if (guardado == null) {
            throw new ValidacionException("El pedido que intenta editar no existe en la base de datos.");
        }
        if (ESTADO_FINAL.equals(guardado.getEstado())) {
            throw new ValidacionException("Regla R1: un pedido en estado '" + ESTADO_FINAL + "' no puede editarse.");
        }
        int actual = Pedido.ESTADOS_VALIDOS.indexOf(guardado.getEstado());
        int nuevo = Pedido.ESTADOS_VALIDOS.indexOf(pedidoEditado.getEstado());
        if (nuevo != actual && nuevo != actual + 1) {
            throw new ValidacionException("Regla R1: desde '" + guardado.getEstado() + "' solo se puede avanzar a '"
                    + Pedido.ESTADOS_VALIDOS.get(actual + 1) + "'.");
        }
        clienteDAO.guardarOActualizar(pedidoEditado.getCliente());
        pedidoDAO.actualizar(pedidoEditado);
    }

    public void eliminarPedido(String codigoPedido) throws ValidacionException, PersistenciaException {
        Pedido guardado = pedidoDAO.buscarPorCodigo(codigoPedido);
        if (guardado == null) {
            throw new ValidacionException("El pedido " + codigoPedido + " no existe.");
        }
        if (ESTADO_FINAL.equals(guardado.getEstado())) {
            throw new ValidacionException("Regla R1: un pedido en estado '" + ESTADO_FINAL + "' no puede eliminarse.");
        }
        pedidoDAO.eliminar(codigoPedido);
    }
}
