package cbustelo.huellas.exameninterfaces.controllers;

import cbustelo.huellas.exameninterfaces.common.AppContext;
import cbustelo.huellas.exameninterfaces.common.SceneNavigator;
import cbustelo.huellas.exameninterfaces.data.VisitaDAO;
import cbustelo.huellas.exameninterfaces.models.Mascota;
import cbustelo.huellas.exameninterfaces.models.Visita;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DetailsController {

    private static final String SIN_DATOS = "--";

    @FXML
    private Label txtNombre;
    @FXML
    private Label txtEspecie;
    @FXML
    private Label txtFechaNacimiento;
    @FXML
    private Label txtDueno;
    @FXML
    private Label txtTelefono;
    @FXML
    private TableView<Visita> tabla;
    @FXML
    private TableColumn<Visita, String> cFechaVisita;
    @FXML
    private TableColumn<Visita, String> cMotivo;
    @FXML
    private TableColumn<Visita, String> cImporte;
    @FXML
    private Label txtTotal;
    @FXML
    private DatePicker dpFechaVisita;
    @FXML
    private TextField tfMotivo;
    @FXML
    private TextField tfImporte;

    private final VisitaDAO visitaDAO;
    private Mascota mascota;

    public DetailsController(VisitaDAO visitaDAO) {
        this.visitaDAO = visitaDAO;
    }

    @FXML
    private void initialize() {
        mascota = (Mascota) AppContext.getInstance().get("mascota");

        cFechaVisita.setCellValueFactory((row) -> new SimpleStringProperty(formatearFecha(row.getValue().getFechaVisita())));
        cMotivo.setCellValueFactory((row) -> new SimpleStringProperty(row.getValue().getMotivo()));
        cImporte.setCellValueFactory((row) -> new SimpleStringProperty(formatearImporte(row.getValue().getImporte())));

        mostrarFicha();
        mostrarVisitas();
        soloImporte(tfImporte);
        limpiarFormulario();
    }

    private void mostrarFicha() {
        txtNombre.setText(mascota.getNombre());
        txtEspecie.setText(mascota.getEspecie().name());
        txtFechaNacimiento.setText(formatearFecha(mascota.getFechaNacimiento()));
        txtDueno.setText(mascota.getNombreDueno());
        txtTelefono.setText(mascota.getTelefonoDueno().isBlank() ? SIN_DATOS : mascota.getTelefonoDueno());
    }

    private void mostrarVisitas() {
        tabla.getItems().setAll(mascota.getVisitas());

        BigDecimal total = BigDecimal.ZERO;
        for (Visita visita : mascota.getVisitas()) {
            if (visita.getImporte() != null) {
                total = total.add(visita.getImporte());
            }
        }
        txtTotal.setText("Total facturado: " + formatearImporte(total));
    }

    private String formatearFecha(LocalDate fecha) {
        if (fecha == null) {
            return SIN_DATOS;
        }
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    private String formatearImporte(BigDecimal importe) {
        if (importe == null) {
            return SIN_DATOS;
        }
        return String.format(Locale.of("es", "ES"), "%,.2f €", importe);
    }

    @FXML
    public void onNuevaVisita(ActionEvent actionEvent) {
        if (hayCamposVacios()) {
            Alert aviso = new Alert(Alert.AlertType.WARNING);
            aviso.initOwner(tfMotivo.getScene().getWindow());
            aviso.setTitle("Nueva visita");
            aviso.setHeaderText(null);
            aviso.setContentText("Debes rellenar los campos obligatorios: fecha, motivo e importe");
            aviso.getDialogPane().getStylesheets().addAll(tfMotivo.getScene().getRoot().getStylesheets());
            aviso.showAndWait();
            return;
        }

        Visita visita = visitaDAO.save(new Visita(
                null,
                dpFechaVisita.getValue(),
                tfMotivo.getText().trim(),
                new BigDecimal(tfImporte.getText().replace(',', '.')),
                mascota));

        mostrarVisitas();
        tabla.scrollTo(visita);
        limpiarFormulario();
    }

    private boolean hayCamposVacios() {
        return dpFechaVisita.getValue() == null
                || tfMotivo.getText().isBlank()
                || !tfImporte.getText().matches(".*\\d.*");
    }

    private void limpiarFormulario() {
        dpFechaVisita.setValue(LocalDate.now());
        tfMotivo.clear();
        tfImporte.clear();
    }

    private void soloImporte(TextField campo) {
        campo.setTextFormatter(new TextFormatter<>((cambio) -> {
            if (cambio.getControlNewText().matches("\\d*([.,]\\d{0,2})?")) {
                return cambio;
            }
            return null;
        }));
    }

    @FXML
    public void onBack(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main_view.fxml", "Clínica Huellas");
    }
}
