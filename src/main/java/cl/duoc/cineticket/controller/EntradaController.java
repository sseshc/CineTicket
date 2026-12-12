package cl.duoc.cineticket.controller;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import cl.duoc.cineticket.dao.EntradaDAO;
import cl.duoc.cineticket.model.Entrada;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class EntradaController {
    @FXML
    private TextField txtBuscar;
    @FXML
    private TableView<Entrada> tablaEntradas;
    @FXML
    private TableColumn<Entrada, String> colCodigo;
    @FXML
    private TableColumn<Entrada, String> colTipo;
    @FXML
    private TableColumn<Entrada, String> colPelicula;
    @FXML
    private TableColumn<Entrada, String> colCliente;
    @FXML
    private TableColumn<Entrada, String> colEstado;
    @FXML
    private TableColumn<Entrada, Number> colPrecio;
    private final EntradaDAO entradaDAO = new EntradaDAO();
    private final ObservableList<Entrada> listaEntradas =
            FXCollections.observableArrayList();
    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colPelicula.setCellValueFactory(new PropertyValueFactory<>("pelicula"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioCalculado"));
        tablaEntradas.setItems(listaEntradas);
        cargarEntradas();
        txtBuscar.textProperty().addListener((observable, anterior, nuevo) -> {
            buscarEntrada();
        });
    }
    public void cargarEntradas() {
        listaEntradas.clear();
        listaEntradas.addAll(entradaDAO.listarEntradas());
    }
    public void buscarEntrada() {
        String texto = txtBuscar.getText().trim();
        listaEntradas.clear();
        if (texto.isEmpty()) {
            cargarEntradas();
        } else {
            listaEntradas.addAll(entradaDAO.buscarEntradas(texto));
        }
    }
    public void mostrarTodas() {
        txtBuscar.clear();
        cargarEntradas();
    }
    @FXML
    public void abrirFormulario() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/cl/duoc/cineticket/agregar-entrada.fxml")
            );
            Stage stage = new Stage();
            stage.setTitle("Registrar entrada");
            stage.setScene(new Scene(loader.load()));
            stage.showAndWait();
            cargarEntradas();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void editarEntrada() {

        Entrada entrada = tablaEntradas.getSelectionModel().getSelectedItem();

        if (entrada == null) {
            mostrarMensaje("Selecciona una entrada para editar.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/cl/duoc/cineticket/agregar-entrada.fxml")
            );

            Stage stage = new Stage();
            stage.setTitle("Editar entrada");
            stage.setScene(new Scene(loader.load()));

            AgregarEntradaController controller = loader.getController();
            controller.cargarDatos(entrada);

            stage.showAndWait();

            cargarEntradas();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void mostrarMensaje(String mensaje) {
        javafx.scene.control.Alert alerta =
                new javafx.scene.control.Alert(
                        javafx.scene.control.Alert.AlertType.INFORMATION
                );
        alerta.setTitle("CineTicket");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    @FXML
    public void eliminarEntrada() {
        Entrada entrada = tablaEntradas.getSelectionModel().getSelectedItem();
        if (entrada == null) {
            mostrarMensaje("Selecciona una entrada para eliminar.");
            return;
        }
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Eliminar entrada");
        alerta.setHeaderText(null);
        alerta.setContentText("¿Estás seguro de eliminar la entrada "
                + entrada.getCodigo() + "?");
        if (alerta.showAndWait().get() == ButtonType.OK) {
            entradaDAO.eliminarEntrada(entrada.getCodigo());
            cargarEntradas();
            mostrarMensaje("Entrada eliminada correctamente.");
        }
    }

}
