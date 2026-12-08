package cl.duoc.bajondelosandes.eftbajondelosandes.model;

import cl.duoc.bajondelosandes.eftbajondelosandes.exception.ValidacionException;
import java.util.List;

public class PedidoPersonalizado extends Pedido {
    public static final List<String> PICANTES_VALIDOS = List.of("Sin ají", "Suave", "Extra picante");
    public static final int VALOR_EXTRA = 800;

    private int cantidadExtras;
    private String nivelPicante;

    public PedidoPersonalizado(String codigoPedido, String productoPrincipal, int cantidad, int precioBase,
                               String estado, Cliente cliente, int cantidadExtras, String nivelPicante) throws ValidacionException {
        super(codigoPedido, productoPrincipal, cantidad, precioBase, estado, cliente);
        setCantidadExtras(cantidadExtras);
        setNivelPicante(nivelPicante);
    }

    @Override
    public int calcularTotal() {
        return (getPrecioBase() * getCantidad()) + (VALOR_EXTRA * cantidadExtras);
    }

    @Override
    public String getTipoPedido() {
        return "PERSONALIZADO";
    }

    @Override
    public String generarTicketCocina() {
        return "[" + getCodigoPedido() + "] PERSONALIZADO: " + getCantidad() + "x " + getProductoPrincipal()
                + " | +" + cantidadExtras + " extras | Ají: " + nivelPicante;
    }

    public int getCantidadExtras() { return cantidadExtras; }

    public void setCantidadExtras(int cantidadExtras) throws ValidacionException {
        if (cantidadExtras < 0 || cantidadExtras > 5) {
            throw new ValidacionException("La cantidad de ingredientes extra debe ser entre 0 y 5.");
        }
        this.cantidadExtras = cantidadExtras;
    }

    public String getNivelPicante() { return nivelPicante; }

    public void setNivelPicante(String nivelPicante) throws ValidacionException {
        if (nivelPicante == null || !PICANTES_VALIDOS.contains(nivelPicante)) {
            throw new ValidacionException("Debe seleccionar un nivel de picante válido.");
        }
        this.nivelPicante = nivelPicante;
    }
}
