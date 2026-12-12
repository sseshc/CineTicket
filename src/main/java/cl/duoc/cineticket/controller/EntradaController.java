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
            Entrada entrada = entradaDAO.buscarEntrada(texto);
            if (entrada != null) {
                listaEntradas.add(entrada);
            }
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
}
