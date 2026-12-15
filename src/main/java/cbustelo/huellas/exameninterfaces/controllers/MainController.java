package cbustelo.huellas.exameninterfaces.controllers;

import cbustelo.huellas.exameninterfaces.data.MascotaDAO;
import cbustelo.huellas.exameninterfaces.models.Especie;
import cbustelo.huellas.exameninterfaces.models.Mascota;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MainController {

    private static final String TODAS = "TODAS";

    @FXML
    private TableColumn<Mascota, Especie> cEspecie;
    @FXML
    private TableColumn<Mascota, String> cDueno;
    @FXML
    private ChoiceBox<String> cbFiltrarEspecie;
    @FXML
    private Label txtTotalFacturado;
    @FXML
    private TextField tfbuscarNombre;
    @FXML
    private TableView<Mascota> table;
    @FXML
    private TableColumn<Mascota, String> cNombre;
    @FXML
    private Label txtTotalEspecies;

    private final MascotaDAO mascotaDAO = new MascotaDAO();

    @FXML
    private void initialize() {
        cNombre.setCellValueFactory((row) -> new SimpleStringProperty(row.getValue().getNombre()));
        cEspecie.setCellValueFactory((row) -> new SimpleObjectProperty<>(row.getValue().getEspecie()));
        cDueno.setCellValueFactory((row) -> new SimpleStringProperty(row.getValue().getNombreDueno()));

        cargarEspecies();
        cargarDatosEjemplo();
        actualizarTabla();

        tfbuscarNombre.textProperty().addListener((observable, anterior, nuevo) -> actualizarTabla());
        cbFiltrarEspecie.setOnAction((event) -> actualizarTabla());
    }

    private void cargarEspecies() {
        cbFiltrarEspecie.getItems().add(TODAS);
        for (Especie especie : Especie.values()) {
            cbFiltrarEspecie.getItems().add(especie.name());
        }
        cbFiltrarEspecie.setValue(TODAS);
    }

    private void actualizarTabla() {
        String nombre = tfbuscarNombre.getText().trim().toLowerCase();
        String especie = cbFiltrarEspecie.getValue();

        List<Mascota> coincidencias = new ArrayList<>();
        for (Mascota mascota : mascotaDAO.findAll()) {
            boolean coincideNombre = mascota.getNombre().toLowerCase().contains(nombre);
            boolean coincideEspecie = especie.equals(TODAS) || mascota.getEspecie().name().equals(especie);
            if (coincideNombre && coincideEspecie) {
                coincidencias.add(mascota);
            }
        }
        table.getItems().setAll(coincidencias);
    }

    private void cargarDatosEjemplo() {
        mascotaDAO.save(new Mascota(null, "Luna", Especie.PERRO, LocalDate.of(2020, 5, 14), "Ana García", "600000001"));
        mascotaDAO.save(new Mascota(null, "Michi", Especie.GATO, LocalDate.of(2021, 9, 2), "Luis Romero", "600000002"));
        mascotaDAO.save(new Mascota(null, "Copo", Especie.CONEJO, LocalDate.of(2023, 3, 21), "Eva Martín", "600000003"));
        mascotaDAO.save(new Mascota(null, "Kiwi", Especie.PAJARO, LocalDate.of(2024, 1, 10), "Carlos Vega", "600000004"));
        mascotaDAO.save(new Mascota(null, "Rocky", Especie.PERRO, LocalDate.of(2018, 11, 30), "Marta Ruiz", "600000005"));
        mascotaDAO.save(new Mascota(null, "Nala", Especie.GATO, LocalDate.of(2022, 7, 8), "Ana García", "600000001"));
        mascotaDAO.save(new Mascota(null, "Tuga", Especie.OTRO, LocalDate.of(2015, 4, 17), "Pablo Sanz", "600000006"));
    }

    @FXML
    public void onDelete(ActionEvent actionEvent) {
        Mascota seleccionada = table.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            Alert aviso = crearAlerta(Alert.AlertType.WARNING, "Selecciona una mascota de la tabla");
            aviso.showAndWait();
            return;
        }

        Alert confirmacion = crearAlerta(Alert.AlertType.CONFIRMATION,
                "¿Seguro que deseas eliminar a " + seleccionada.getNombre() + "?");
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            mascotaDAO.deleteById(seleccionada.getId());
            actualizarTabla();
        }
    }

    private Alert crearAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.initOwner(table.getScene().getWindow());
        alerta.setTitle("Eliminar mascota");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.getDialogPane().getStylesheets().addAll(table.getScene().getRoot().getStylesheets());
        return alerta;
    }

    @FXML
    public void onNewRegister(ActionEvent actionEvent) {
    }

    @FXML
    public void onDetails(ActionEvent actionEvent) {
    }
}
