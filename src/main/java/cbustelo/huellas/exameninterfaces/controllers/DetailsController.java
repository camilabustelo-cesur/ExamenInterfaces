package cbustelo.huellas.exameninterfaces.controllers;

import cbustelo.huellas.exameninterfaces.common.AppContext;
import cbustelo.huellas.exameninterfaces.common.SceneNavigator;
import cbustelo.huellas.exameninterfaces.models.Mascota;
import cbustelo.huellas.exameninterfaces.models.Visita;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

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

    private Mascota mascota;

    @FXML
    private void initialize() {
        mascota = (Mascota) AppContext.getInstance().get("mascota");

        cFechaVisita.setCellValueFactory((row) -> new SimpleStringProperty(formatearFecha(row.getValue().getFechaVisita())));
        cMotivo.setCellValueFactory((row) -> new SimpleStringProperty(row.getValue().getMotivo()));
        cImporte.setCellValueFactory((row) -> new SimpleStringProperty(formatearImporte(row.getValue().getImporte())));

        mostrarFicha();
        mostrarVisitas();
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
        SceneNavigator.navigateToInjection("visit_view.fxml", "Nueva visita");
    }

    @FXML
    public void onBack(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("main_view.fxml", "Clínica Huellas");
    }
}
