package cl.duoc.bajondelosandes.eftbajondelosandes.controller;

import cl.duoc.bajondelosandes.eftbajondelosandes.HelloApplication;
import cl.duoc.bajondelosandes.eftbajondelosandes.dao.ClienteDAOImpl;
import cl.duoc.bajondelosandes.eftbajondelosandes.dao.PedidoDAOImpl;
import cl.duoc.bajondelosandes.eftbajondelosandes.exception.PersistenciaException;
import cl.duoc.bajondelosandes.eftbajondelosandes.model.Pedido;
import cl.duoc.bajondelosandes.eftbajondelosandes.repository.PedidoRepository;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class PrincipalController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<Pedido> tablaPedidos;
    @FXML private TableColumn<Pedido, String> colCodigo;
    @FXML private TableColumn<Pedido, String> colTipo;
    @FXML private TableColumn<Pedido, String> colProducto;
    @FXML private TableColumn<Pedido, Integer> colCantidad;
    @FXML private TableColumn<Pedido, String> colCliente;
    @FXML private TableColumn<Pedido, String> colEstado;
    @FXML private TableColumn<Pedido, Integer> colTotal;
    @FXML private Label lblResumen;

    private final PedidoRepository repository = new PedidoRepository(new PedidoDAOImpl(), new ClienteDAOImpl());
    private final ObservableList<Pedido> listaMaster = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigoPedido()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoPedido()));
        colProducto.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getProductoPrincipal()));
        colCantidad.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getCantidad()).asObject());
        colCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().toString()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colTotal.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().calcularTotal()).asObject());
        colTotal.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Integer valor, boolean empty) {
                super.updateItem(valor, empty);
                setText(empty || valor == null ? null : String.format("$%,d", valor).replace(',', '.'));
            }
        });


        FilteredList<Pedido> listaFiltrada = new FilteredList<>(listaMaster, p -> true);
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> {
            String filtro = (newVal == null) ? "" : newVal.trim().toLowerCase();
            listaFiltrada.setPredicate(p -> p.coincideCon(filtro));
            actualizarResumen(listaFiltrada.size());
        });

        tablaPedidos.setItems(listaFiltrada);
        recargarTabla();
    }

    public void recargarTabla() {
        try {
            listaMaster.setAll(repository.obtenerTodosLosPedidos());
            actualizarResumen(tablaPedidos.getItems().size());
        } catch (PersistenciaException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", e.getMessage());
        }
    }

    private void actualizarResumen(int visibles) {
        lblResumen.setText("Mostrando " + visibles + " de " + listaMaster.size() + " pedidos registrados");
    }

    @FXML
    private void abrirFormularioCrear() {
        abrirModal(null);
    }

    @FXML
    private void abrirFormularioEditar() {
        Pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione un pedido de la tabla para editar.");
            return;
        }
        if ("Entregado".equals(seleccionado.getEstado())) {
            mostrarAlerta(Alert.AlertType.WARNING, "Acción bloqueada (Regla R1)", "Los pedidos en estado 'Entregado' no pueden editarse.");
            return;
        }
        abrirModal(seleccionado);
    }

    private void abrirModal(Pedido pedidoEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("formulario-view.fxml"));
            Scene scene = new Scene(loader.load());
            FormularioController ctrl = loader.getController();
            ctrl.configurar(repository, this, pedidoEditar);

            Stage modal = new Stage();
            modal.setTitle(pedidoEditar == null ? "Nuevo Pedido" : "Editar Pedido " + pedidoEditar.getCodigoPedido());
            modal.initModality(Modality.APPLICATION_MODAL);
            modal.setScene(scene);
            modal.showAndWait();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Vista", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    @FXML
    private void verTicketCocina() {
        Pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione un pedido para ver su ticket KDS.");
            return;
        }
        mostrarAlerta(Alert.AlertType.INFORMATION, "Ticket Cocina KDS", seleccionado.generarTicketCocina()
                + "\nCliente: " + seleccionado.getCliente().toString()
                + " - pedidos registrados: " + seleccionado.getCliente().cantidadPedidos()
                + "\nTotal a cobrar: $" + seleccionado.calcularTotal());
    }

    @FXML
    private void eliminarPedido() {
        Pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione un pedido de la tabla para eliminar.");
            return;
        }
        if ("Entregado".equals(seleccionado.getEstado())) {
            mostrarAlerta(Alert.AlertType.WARNING, "Acción bloqueada (Regla R1)", "Los pedidos en estado 'Entregado' no pueden eliminarse.");
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Está seguro de eliminar el pedido " + seleccionado.getCodigoPedido() + "?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.YES) {
            try {
                repository.eliminarPedido(seleccionado.getCodigoPedido());
                recargarTabla();
            } catch (Exception e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
            }
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
