package cbustelo.huellas.exameninterfaces.controllers;

import cbustelo.huellas.exameninterfaces.common.SceneNavigator;
import cbustelo.huellas.exameninterfaces.data.MascotaDAO;
import cbustelo.huellas.exameninterfaces.models.Especie;
import cbustelo.huellas.exameninterfaces.models.Mascota;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

public class RegisterController {

    @FXML
    private TextField tfNombre;
    @FXML
    private ChoiceBox<Especie> cbEspecie;
    @FXML
    private DatePicker dpFechaNacimiento;
    @FXML
    private TextField tfDueno;
    @FXML
    private TextField tfTelefono;

    private final MascotaDAO mascotaDAO;

    public RegisterController(MascotaDAO mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    @FXML
    private void initialize() {
        cbEspecie.getItems().addAll(Especie.values());
        soloNumeros(tfTelefono);
    }

    private void soloNumeros(TextField campo) {
        campo.setTextFormatter(new TextFormatter<>((cambio) -> {
            if (cambio.getControlNewText().matches("\\d*")) {
                return cambio;
            }
            return null;
        }));
    }

    @FXML
    public void onSave(ActionEvent actionEvent) {
        if (hayCamposVacios()) {
            Alert aviso = new Alert(Alert.AlertType.WARNING);
            aviso.initOwner(tfNombre.getScene().getWindow());
            aviso.setTitle("Nueva mascota");
            aviso.setHeaderText(null);
            aviso.setContentText("Debes rellenar los campos obligatorios: nombre, especie y dueño");
            aviso.getDialogPane().getStylesheets().addAll(tfNombre.getScene().getRoot().getStylesheets());
            aviso.showAndWait();
            return;
        }

        mascotaDAO.save(new Mascota(
                null,
                tfNombre.getText().trim(),
                cbEspecie.getValue(),
                dpFechaNacimiento.getValue(),
                tfDueno.getText().trim(),
                tfTelefono.getText().trim()));
        volver();
    }

    @FXML
    public void onBack(ActionEvent actionEvent) {
        volver();
    }

    private boolean hayCamposVacios() {
        return tfNombre.getText().isBlank()
                || cbEspecie.getValue() == null
                || tfDueno.getText().isBlank();
    }

    private void volver() {
        SceneNavigator.navigateToInjection("main_view.fxml", "Clínica Huellas");
    }
}
