package cl.duoc.bajondelosandes.eftbajondelosandes.model;

import cl.duoc.bajondelosandes.eftbajondelosandes.exception.ValidacionException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Cliente {
    private String rut;
    private String nombreCompleto;
    private String telefono;
    private final List<Pedido> pedidos = new ArrayList<>();

    public Cliente(String rut, String nombreCompleto, String telefono) throws ValidacionException {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    public String getRut() { return rut; }

    public void setRut(String rut) throws ValidacionException {
        if (rut == null || rut.trim().isEmpty()) {
            throw new ValidacionException("El RUT del cliente es obligatorio.");
        }
        if (!rut.trim().matches("^\\d{1,2}\\.?\\d{3}\\.?\\d{3}-[0-9kK]$")) {
            throw new ValidacionException("El RUT debe tener formato 12.345.678-9 (con guion y dígito verificador).");
        }
        this.rut = rut.trim().toUpperCase();
    }

    public String getNombreCompleto() { return nombreCompleto; }

    public void setNombreCompleto(String nombreCompleto) throws ValidacionException {
        if (nombreCompleto == null || nombreCompleto.trim().length() < 3) {
            throw new ValidacionException("El nombre del cliente debe tener al menos 3 caracteres.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getTelefono() { return telefono; }

    public void setTelefono(String telefono) throws ValidacionException {
        if (telefono == null || !telefono.trim().matches("\\d{9}")) {
            throw new ValidacionException("El teléfono debe tener exactamente 9 dígitos numéricos.");
        }
        this.telefono = telefono.trim();
    }

    public List<Pedido> getPedidos() {
        return Collections.unmodifiableList(pedidos);
    }

    public int cantidadPedidos() {
        return pedidos.size();
    }

    public void agregarPedido(Pedido pedido) {
        if (pedido != null && !pedidos.contains(pedido)) {
            pedidos.add(pedido);
        }
    }

    public boolean quitarPedido(String codigoPedido) {
        Iterator<Pedido> it = pedidos.iterator();
        while (it.hasNext()) {
            if (it.next().getCodigoPedido().equals(codigoPedido)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return nombreCompleto + " (" + rut + ")";
    }
}
