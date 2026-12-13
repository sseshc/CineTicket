package cl.duoc.cineticket.controller;
import cl.duoc.cineticket.dao.EntradaDAO;
import cl.duoc.cineticket.dao.ClienteDAO;
import cl.duoc.cineticket.model.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.time.LocalDate;
public class AgregarEntradaController {
    @FXML private Label lblTitulo;
    @FXML private Button btnGuardar;
    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtPelicula;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtHorario;
    @FXML private TextField txtAsiento;
    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtCorreo;
    @FXML private TextField txtSector;
    @FXML private TextField txtFila;
    @FXML private TextField txtProyeccion;
    @FXML private CheckBox chkLentes;
    @FXML private TextField txtCategoria;
    @FXML private TextField txtBeneficio;
    private final EntradaDAO entradaDAO = new EntradaDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private Entrada entradaEditando = null;

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("NORMAL", "3D", "VIP");
        cambiarTipo();
        cmbTipo.setOnAction(event -> cambiarTipo());
    }
    public void cambiarTipo() {
        String tipo = cmbTipo.getValue();
        txtSector.setVisible("NORMAL".equals(tipo));
        txtSector.setManaged("NORMAL".equals(tipo));
        txtFila.setVisible("NORMAL".equals(tipo));
        txtFila.setManaged("NORMAL".equals(tipo));
        txtProyeccion.setVisible("3D".equals(tipo));
        txtProyeccion.setManaged("3D".equals(tipo));
        chkLentes.setVisible("3D".equals(tipo));
        chkLentes.setManaged("3D".equals(tipo));
        txtCategoria.setVisible("VIP".equals(tipo));
        txtCategoria.setManaged("VIP".equals(tipo));
        txtBeneficio.setVisible("VIP".equals(tipo));
        txtBeneficio.setManaged("VIP".equals(tipo));
    }
    public void cargarDatos(Entrada entrada) {
        entradaEditando = entrada;
        lblTitulo.setText("EDITAR ENTRADA");
        btnGuardar.setText("Actualizar");
        txtCodigo.setText(entrada.getCodigo());
        txtCodigo.setDisable(true);
        cmbTipo.setValue(entrada.getTipo());
        cmbTipo.setDisable(true);
        txtPelicula.setText(entrada.getPelicula());
        dpFecha.setValue(entrada.getFecha());
        txtHorario.setText(entrada.getHorario());
        txtAsiento.setText(entrada.getNumeroAsiento());
        txtRut.setText(entrada.getCliente().getRut());
        txtNombre.setText(entrada.getCliente().getNombre());
        txtCorreo.setText(entrada.getCliente().getCorreo());
        cambiarTipo();
        if (entrada.getTipo().equals("NORMAL")) {
            txtSector.setText(entrada.getSector());
            txtFila.setText(entrada.getFila());

        } else if (entrada.getTipo().equals("3D")) {
            txtProyeccion.setText(entrada.getTipoProyeccion());
            chkLentes.setSelected(entrada.isLentesIncluidos());

        } else if (entrada.getTipo().equals("VIP")) {
            txtCategoria.setText(entrada.getCategoriaAsiento());
            txtBeneficio.setText(entrada.getBeneficioIncluido());
        }
    }

    @FXML
    public void guardarEntrada() {
        try {
            String codigo = txtCodigo.getText().trim();
            String tipo = cmbTipo.getValue();
            String pelicula = txtPelicula.getText().trim();
            LocalDate fecha = dpFecha.getValue();
            String horario = txtHorario.getText().trim();
            String asiento = txtAsiento.getText().trim();
            String rut = txtRut.getText().trim();
            String nombre = txtNombre.getText().trim();
            String correo = txtCorreo.getText().trim();
            if (codigo.isEmpty() || tipo == null || pelicula.isEmpty()
                    || fecha == null || horario.isEmpty()
                    || asiento.isEmpty() || rut.isEmpty()
                    || nombre.isEmpty() || correo.isEmpty()) {
                mostrarMensaje("Completa todos los campos obligatorios.");
                return;
            }
            if (entradaEditando == null && entradaDAO.buscarEntrada(codigo) != null) {
                mostrarMensaje("Ya existe una entrada con ese código.");
                return;
            }
            Cliente cliente = clienteDAO.buscarCliente(rut);
            if (cliente == null) {
                cliente = new Cliente(rut, nombre, correo);
                clienteDAO.registrarCliente(cliente);
            } else {
                cliente = new Cliente(rut, nombre, correo);
                clienteDAO.actualizarCliente(cliente);
            }
            String estado = "DISPONIBLE";
            if (entradaEditando != null) {
                estado = entradaEditando.getEstado();
            }
            Entrada entrada;
            if (tipo.equals("NORMAL")) {
                entrada = new EntradaNormal(
                        codigo, pelicula, fecha, horario, asiento,
                        estado, 6500,
                        txtSector.getText(), txtFila.getText(), cliente
                );
            } else if (tipo.equals("3D")) {
                entrada = new Entrada3D(
                        codigo, pelicula, fecha, horario, asiento,
                        estado, 7500,
                        txtProyeccion.getText(),
                        chkLentes.isSelected(), cliente
                );
            } else {
                entrada = new EntradaVIP(
                        codigo, pelicula, fecha, horario, asiento,
                        estado, 10000,
                        txtCategoria.getText(),
                        txtBeneficio.getText(), cliente
                );
            }

            if (entradaEditando == null) {
                entradaDAO.registrarEntrada(entrada);
                mostrarMensaje("Entrada registrada correctamente.");
            } else {
                entradaDAO.actualizarEntrada(entrada);
                mostrarMensaje("Entrada actualizada correctamente.");
            }
            Stage ventana = (Stage) txtCodigo.getScene().getWindow();
            ventana.close();
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage());
        }
    }
    @FXML
    public void cancelar() {
        Stage ventana = (Stage) txtCodigo.getScene().getWindow();
        ventana.close();
    }
    public void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("CineTicket");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}