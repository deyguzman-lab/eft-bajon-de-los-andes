package cl.duoc.bajondelosandes.eftbajondelosandes.model;

import cl.duoc.bajondelosandes.eftbajondelosandes.exception.ValidacionException;
import java.util.List;

public class PedidoEstandar extends Pedido {
    public static final List<String> EMPAQUES_VALIDOS = List.of("Bandeja local", "Bolsa para llevar");

    private int numeroBuzzer;
    private String tipoEmpaque;

    public PedidoEstandar(String codigoPedido, String productoPrincipal, int cantidad, int precioBase,
                          String estado, Cliente cliente, int numeroBuzzer, String tipoEmpaque) throws ValidacionException {
        super(codigoPedido, productoPrincipal, cantidad, precioBase, estado, cliente);
        setNumeroBuzzer(numeroBuzzer);
        setTipoEmpaque(tipoEmpaque);
    }

    @Override
    public int calcularTotal() {
        return getPrecioBase() * getCantidad();
    }

    @Override
    public String getTipoPedido() {
        return "ESTANDAR";
    }

    @Override
    public String generarTicketCocina() {
        return "[" + getCodigoPedido() + "] ESTÁNDAR: " + getCantidad() + "x " + getProductoPrincipal()
                + " | Buzzer #" + numeroBuzzer + " (" + tipoEmpaque + ")";
    }

    public int getNumeroBuzzer() { return numeroBuzzer; }

    public void setNumeroBuzzer(int numeroBuzzer) throws ValidacionException {
        if (numeroBuzzer < 1 || numeroBuzzer > 50) {
            throw new ValidacionException("El número de buzzer debe estar entre 1 y 50.");
        }
        this.numeroBuzzer = numeroBuzzer;
    }

    public String getTipoEmpaque() { return tipoEmpaque; }

    public void setTipoEmpaque(String tipoEmpaque) throws ValidacionException {
        if (tipoEmpaque == null || !EMPAQUES_VALIDOS.contains(tipoEmpaque)) {
            throw new ValidacionException("Debe elegir Bandeja local o Bolsa para llevar.");
        }
        this.tipoEmpaque = tipoEmpaque;
    }
}
