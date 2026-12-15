package cl.duoc.bajondelosandes.eftbajondelosandes.model;

import cl.duoc.bajondelosandes.eftbajondelosandes.exception.ValidacionException;
import java.util.List;

public abstract class Pedido implements Comandable {
    public static final List<String> PRODUCTOS_VALIDOS = List.of("Completo", "As", "Chacarero", "Papas Fritas");
    public static final List<String> ESTADOS_VALIDOS = List.of("Recibido", "En preparación", "Listo en KDS", "Entregado");

    private final String codigoPedido;
    private String productoPrincipal;
    private int cantidad;
    private int precioBase;
    private String estado;
    private Cliente cliente;

    public Pedido(String codigoPedido, String productoPrincipal, int cantidad, int precioBase, String estado, Cliente cliente) throws ValidacionException {
        if (codigoPedido == null || !codigoPedido.trim().toUpperCase().matches("^BAJ-\\d{3}$")) {
            throw new ValidacionException("El código debe tener el formato BAJ-001 (tres dígitos).");
        }
        this.codigoPedido = codigoPedido.trim().toUpperCase();
        setProductoPrincipal(productoPrincipal);
        setCantidad(cantidad);
        setPrecioBase(precioBase);
        setEstado(estado);
        setCliente(cliente);
    }

    public boolean coincideCon(String filtro) {
        if (filtro == null || filtro.trim().isEmpty()) {
            return true;
        }
        String f = filtro.trim().toLowerCase();
        return codigoPedido.toLowerCase().contains(f)
                || cliente.getRut().toLowerCase().contains(f)
                || cliente.getNombreCompleto().toLowerCase().contains(f);
    }

    public boolean coincideCon(String filtro, String tipo) {
        boolean tipoCoincide = tipo == null || tipo.isEmpty() || "Todos".equals(tipo) || tipo.equals(getTipoPedido());
        return tipoCoincide && coincideCon(filtro);
    }

    public abstract int calcularTotal();
    public abstract String getTipoPedido();

    public String getCodigoPedido() { return codigoPedido; }
    public String getProductoPrincipal() { return productoPrincipal; }

    public void setProductoPrincipal(String productoPrincipal) throws ValidacionException {
        if (productoPrincipal == null || !PRODUCTOS_VALIDOS.contains(productoPrincipal)) {
            throw new ValidacionException("Debe seleccionar un producto principal válido.");
        }
        this.productoPrincipal = productoPrincipal;
    }

    public int getCantidad() { return cantidad; }

    public void setCantidad(int cantidad) throws ValidacionException {
        if (cantidad < 1 || cantidad > 20) {
            throw new ValidacionException("La cantidad debe estar entre 1 y 20 unidades.");
        }
        this.cantidad = cantidad;
    }

    public int getPrecioBase() { return precioBase; }

    public void setPrecioBase(int precioBase) throws ValidacionException {
        if (precioBase < 2000 || precioBase > 15000) {
            throw new ValidacionException("El precio base debe estar entre $2.000 y $15.000.");
        }
        this.precioBase = precioBase;
    }

    public String getEstado() { return estado; }

    public void setEstado(String estado) throws ValidacionException {
        if (estado == null || !ESTADOS_VALIDOS.contains(estado)) {
            throw new ValidacionException("Estado de pedido no válido.");
        }
        this.estado = estado;
    }

    public Cliente getCliente() { return cliente; }

    public void setCliente(Cliente cliente) throws ValidacionException {
        if (cliente == null) {
            throw new ValidacionException("El pedido debe estar asociado a un cliente.");
        }
        this.cliente = cliente;
    }
}
