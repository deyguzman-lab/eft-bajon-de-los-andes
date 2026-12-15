package cl.duoc.bajondelosandes.eftbajondelosandes.controller;

import cl.duoc.bajondelosandes.eftbajondelosandes.exception.PersistenciaException;
import cl.duoc.bajondelosandes.eftbajondelosandes.exception.ValidacionException;
import cl.duoc.bajondelosandes.eftbajondelosandes.model.*;
import cl.duoc.bajondelosandes.eftbajondelosandes.repository.PedidoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class FormularioController {

    @FXML private Label lblTituloFormulario;
    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private ComboBox<String> cmbProducto;
    @FXML private TextField txtCantidad;
    @FXML private TextField txtPrecioBase;
    @FXML private ComboBox<String> cmbEstado;

    @FXML private TextField txtRutCliente;
    @FXML private TextField txtNombreCliente;
    @FXML private TextField txtTelefonoCliente;

    @FXML private TextField txtBuzzer;
    @FXML private ComboBox<String> cmbEmpaque;
    @FXML private TextField txtExtras;
    @FXML private ComboBox<String> cmbPicante;

    private PedidoRepository repository;
    private PrincipalController principalController;
    private boolean modoEdicion = false;

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("ESTANDAR", "PERSONALIZADO");
        cmbProducto.getItems().addAll(Pedido.PRODUCTOS_VALIDOS);
        cmbEmpaque.getItems().addAll(PedidoEstandar.EMPAQUES_VALIDOS);
        cmbPicante.getItems().addAll(PedidoPersonalizado.PICANTES_VALIDOS);

        cmbTipo.setValue("ESTANDAR");
        cmbEstado.getItems().add("Recibido");
        cmbEstado.setValue("Recibido");
        cmbEstado.setDisable(true);
        onCambioTipo();
    }

    public void configurar(PedidoRepository repository, PrincipalController principalController, Pedido pedidoEditar) {
        this.repository = repository;
        this.principalController = principalController;

        if (pedidoEditar != null) {
            this.modoEdicion = true;
            lblTituloFormulario.setText("Editar Pedido " + pedidoEditar.getCodigoPedido());
            txtCodigo.setText(pedidoEditar.getCodigoPedido());
            txtCodigo.setDisable(true);

            cmbTipo.setValue(pedidoEditar.getTipoPedido());
            cmbProducto.setValue(pedidoEditar.getProductoPrincipal());
            txtCantidad.setText(String.valueOf(pedidoEditar.getCantidad()));
            txtPrecioBase.setText(String.valueOf(pedidoEditar.getPrecioBase()));

            cmbEstado.setDisable(false);
            cmbEstado.getItems().clear();
            int idxActual = Pedido.ESTADOS_VALIDOS.indexOf(pedidoEditar.getEstado());
            cmbEstado.getItems().add(pedidoEditar.getEstado());
            if (idxActual + 1 < Pedido.ESTADOS_VALIDOS.size()) {
                cmbEstado.getItems().add(Pedido.ESTADOS_VALIDOS.get(idxActual + 1));
            }
            cmbEstado.setValue(pedidoEditar.getEstado());

            txtRutCliente.setText(pedidoEditar.getCliente().getRut());
            txtNombreCliente.setText(pedidoEditar.getCliente().getNombreCompleto());
            txtTelefonoCliente.setText(pedidoEditar.getCliente().getTelefono());

            if (pedidoEditar instanceof PedidoEstandar est) {
                txtBuzzer.setText(String.valueOf(est.getNumeroBuzzer()));
                cmbEmpaque.setValue(est.getTipoEmpaque());
            } else if (pedidoEditar instanceof PedidoPersonalizado per) {
                txtExtras.setText(String.valueOf(per.getCantidadExtras()));
                cmbPicante.setValue(per.getNivelPicante());
            }
            onCambioTipo();
        }
    }

    @FXML
    private void onCambioTipo() {
        boolean esEstandar = "ESTANDAR".equals(cmbTipo.getValue());
        txtBuzzer.setDisable(!esEstandar);
        cmbEmpaque.setDisable(!esEstandar);
        if (!esEstandar) {
            txtBuzzer.clear();
            cmbEmpaque.setValue(null);
        }

        txtExtras.setDisable(esEstandar);
        cmbPicante.setDisable(esEstandar);
        if (esEstandar) {
            txtExtras.clear();
            cmbPicante.setValue(null);
        }
    }


    @FXML
    private void guardarPedido() {
        try {
            int cantidad = leerEntero(txtCantidad, "Cantidad");
            int precioBase = leerEntero(txtPrecioBase, "Precio base");
            Cliente cliente = new Cliente(txtRutCliente.getText(), txtNombreCliente.getText(), txtTelefonoCliente.getText());

            Pedido pedido;
            if ("ESTANDAR".equals(cmbTipo.getValue())) {
                int buzzer = leerEntero(txtBuzzer, "N° de buzzer");
                pedido = new PedidoEstandar(txtCodigo.getText(), cmbProducto.getValue(), cantidad, precioBase,
                        cmbEstado.getValue(), cliente, buzzer, cmbEmpaque.getValue());
            } else {
                int extras = leerEntero(txtExtras, "Cantidad de extras");
                pedido = new PedidoPersonalizado(txtCodigo.getText(), cmbProducto.getValue(), cantidad, precioBase,
                        cmbEstado.getValue(), cliente, extras, cmbPicante.getValue());
            }

            if (modoEdicion) {
                repository.actualizarPedido(pedido);
            } else {
                repository.registrarPedido(pedido);
            }

            principalController.recargarTabla();
            cerrarVentana();
        } catch (ValidacionException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private int leerEntero(TextField campo, String nombre) throws ValidacionException {
        String texto = campo.getText() == null ? "" : campo.getText().trim();
        if (texto.isEmpty()) {
            throw new ValidacionException("El campo '" + nombre + "' es obligatorio.");
        }
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new ValidacionException("El campo '" + nombre + "' debe ser un número entero (sin puntos ni letras).");
        }
    }

    @FXML
    private void cerrarVentana() {
        ((Stage) txtCodigo.getScene().getWindow()).close();
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de Validación");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
