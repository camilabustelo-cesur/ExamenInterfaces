package cbustelo.huellas.exameninterfaces.controllers;

import cbustelo.huellas.exameninterfaces.common.AppContext;
import cbustelo.huellas.exameninterfaces.common.SceneNavigator;
import cbustelo.huellas.exameninterfaces.data.VisitaDAO;
import cbustelo.huellas.exameninterfaces.models.Mascota;
import cbustelo.huellas.exameninterfaces.models.Visita;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

import java.math.BigDecimal;
import java.time.LocalDate;

public class VisitController {

    @FXML
    private Label txtTitulo;
    @FXML
    private DatePicker dpFechaVisita;
    @FXML
    private TextField tfMotivo;
    @FXML
    private TextField tfImporte;

    private final VisitaDAO visitaDAO;
    private Mascota mascota;

    public VisitController(VisitaDAO visitaDAO) {
        this.visitaDAO = visitaDAO;
    }

    @FXML
    private void initialize() {
        mascota = (Mascota) AppContext.getInstance().get("mascota");

        txtTitulo.setText("Nueva visita de " + mascota.getNombre());
        dpFechaVisita.setValue(LocalDate.now());
        soloImporte(tfImporte);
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
    public void onSave(ActionEvent actionEvent) {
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

        visitaDAO.save(new Visita(
                null,
                dpFechaVisita.getValue(),
                tfMotivo.getText().trim(),
                new BigDecimal(tfImporte.getText().replace(',', '.')),
                mascota));
        volver();
    }

    @FXML
    public void onBack(ActionEvent actionEvent) {
        volver();
    }

    private boolean hayCamposVacios() {
        return dpFechaVisita.getValue() == null
                || tfMotivo.getText().isBlank()
                || !tfImporte.getText().matches(".*\\d.*");
    }

    private void volver() {
        SceneNavigator.navigateToInjection("details_view.fxml", "Detalles de mascota");
    }
}
