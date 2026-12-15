package cl.duoc.bajondelosandes.eftbajondelosandes.dao;

import cl.duoc.bajondelosandes.eftbajondelosandes.conexion.ConexionBD;
import cl.duoc.bajondelosandes.eftbajondelosandes.exception.PersistenciaException;
import cl.duoc.bajondelosandes.eftbajondelosandes.exception.ValidacionException;
import cl.duoc.bajondelosandes.eftbajondelosandes.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAOImpl implements PedidoDAO {

    @Override
    public void insertar(Pedido pedido) throws PersistenciaException {
        String sql = "INSERT INTO pedido (codigo_pedido, tipo_pedido, producto_principal, cantidad, precio_base, " +
                "estado, rut_cliente, numero_buzzer, tipo_empaque, cantidad_extras, nivel_picante) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pedido.getCodigoPedido());
            ps.setString(2, pedido.getTipoPedido());
            ps.setString(3, pedido.getProductoPrincipal());
            ps.setInt(4, pedido.getCantidad());
            ps.setInt(5, pedido.getPrecioBase());
            ps.setString(6, pedido.getEstado());
            ps.setString(7, pedido.getCliente().getRut());

            if (pedido instanceof PedidoEstandar est) {
                ps.setInt(8, est.getNumeroBuzzer());
                ps.setString(9, est.getTipoEmpaque());
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.VARCHAR);
            } else if (pedido instanceof PedidoPersonalizado per) {
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.VARCHAR);
                ps.setInt(10, per.getCantidadExtras());
                ps.setString(11, per.getNivelPicante());
            }
            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("No se registró ninguna fila al insertar el pedido " + pedido.getCodigoPedido() + ".");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al registrar el pedido en la base de datos.", e);
        }
    }

    @Override
    public void actualizar(Pedido pedido) throws PersistenciaException {
        String sql = "UPDATE pedido SET tipo_pedido=?, producto_principal=?, cantidad=?, precio_base=?, " +
                "estado=?, rut_cliente=?, numero_buzzer=?, tipo_empaque=?, cantidad_extras=?, nivel_picante=? " +
                "WHERE codigo_pedido=?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pedido.getTipoPedido());
            ps.setString(2, pedido.getProductoPrincipal());
            ps.setInt(3, pedido.getCantidad());
            ps.setInt(4, pedido.getPrecioBase());
            ps.setString(5, pedido.getEstado());
            ps.setString(6, pedido.getCliente().getRut());

            if (pedido instanceof PedidoEstandar est) {
                ps.setInt(7, est.getNumeroBuzzer());
                ps.setString(8, est.getTipoEmpaque());
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.VARCHAR);
            } else if (pedido instanceof PedidoPersonalizado per) {
                ps.setNull(7, Types.INTEGER);
                ps.setNull(8, Types.VARCHAR);
                ps.setInt(9, per.getCantidadExtras());
                ps.setString(10, per.getNivelPicante());
            }
            ps.setString(11, pedido.getCodigoPedido());
            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("No se actualizó ninguna fila: el pedido " + pedido.getCodigoPedido() + " no existe.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar el pedido.", e);
        }
    }

    @Override
    public void eliminar(String codigoPedido) throws PersistenciaException {
        String sql = "DELETE FROM pedido WHERE codigo_pedido = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigoPedido);
            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("No se eliminó ninguna fila: el pedido " + codigoPedido + " no existe.");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el pedido.", e);
        }
    }

    @Override
    public Pedido buscarPorCodigo(String codigoPedido) throws PersistenciaException {
        String sql = "SELECT p.*, c.nombre_completo, c.telefono FROM pedido p " +
                "INNER JOIN cliente c ON p.rut_cliente = c.rut WHERE p.codigo_pedido = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigoPedido);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearPedido(rs);
                }
            }
        } catch (SQLException | ValidacionException e) {
            throw new PersistenciaException("Error al buscar el pedido por código.", e);
        }
        return null;
    }

    @Override
    public List<Pedido> listarTodos() throws PersistenciaException {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT p.*, c.nombre_completo, c.telefono FROM pedido p " +
                "INNER JOIN cliente c ON p.rut_cliente = c.rut ORDER BY p.codigo_pedido";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearPedido(rs));
            }
        } catch (SQLException | ValidacionException e) {
            throw new PersistenciaException("Error al listar los pedidos.", e);
        }
        return lista;
    }

    @Override
    public int contarPorCliente(String rutCliente) throws PersistenciaException {
        String sql = "SELECT COUNT(*) FROM pedido WHERE rut_cliente = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rutCliente);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al contar pedidos por cliente.", e);
        }
    }

    @Override
    public int contarActivosPorTipo(String tipoPedido) throws PersistenciaException {
        String sql = "SELECT COUNT(*) FROM pedido WHERE tipo_pedido = ? AND estado <> 'Entregado'";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tipoPedido);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al contar pedidos activos por tipo.", e);
        }
    }

    private Pedido mapearPedido(ResultSet rs) throws SQLException, ValidacionException {
        Cliente cliente = new Cliente(
                rs.getString("rut_cliente"),
                rs.getString("nombre_completo"),
                rs.getString("telefono")
        );
        String codigo = rs.getString("codigo_pedido");
        String tipo = rs.getString("tipo_pedido");
        String producto = rs.getString("producto_principal");
        int cantidad = rs.getInt("cantidad");
        int precio = rs.getInt("precio_base");
        String estado = rs.getString("estado");

        if ("ESTANDAR".equals(tipo)) {
            return new PedidoEstandar(
                    codigo, producto, cantidad, precio, estado, cliente,
                    rs.getInt("numero_buzzer"),
                    rs.getString("tipo_empaque")
            );
        } else {
            return new PedidoPersonalizado(
                    codigo, producto, cantidad, precio, estado, cliente,
                    rs.getInt("cantidad_extras"),
                    rs.getString("nivel_picante")
            );
        }
    }
}

