package cbustelo.huellas.exameninterfaces.controllers;

import cbustelo.huellas.exameninterfaces.common.AppContext;
import cbustelo.huellas.exameninterfaces.common.SceneNavigator;
import cbustelo.huellas.exameninterfaces.data.MascotaDAO;
import cbustelo.huellas.exameninterfaces.data.VisitaDAO;
import cbustelo.huellas.exameninterfaces.models.Especie;
import cbustelo.huellas.exameninterfaces.models.Mascota;
import cbustelo.huellas.exameninterfaces.models.Visita;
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

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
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

    private final MascotaDAO mascotaDAO;
    private final VisitaDAO visitaDAO;

    public MainController(MascotaDAO mascotaDAO, VisitaDAO visitaDAO) {
        this.mascotaDAO = mascotaDAO;
        this.visitaDAO = visitaDAO;
    }

    @FXML
    private void initialize() {
        cNombre.setCellValueFactory((row) -> new SimpleStringProperty(row.getValue().getNombre()));
        cEspecie.setCellValueFactory((row) -> new SimpleObjectProperty<>(row.getValue().getEspecie()));
        cDueno.setCellValueFactory((row) -> new SimpleStringProperty(row.getValue().getNombreDueno()));

        cargarEspecies();
        actualizarTabla();
        actualizarTotales();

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

    private void actualizarTotales() {
        txtTotalEspecies.setText("Totales: " + mascotaDAO.findAll().size()
                + " | Perros: " + contarPorEspecie(Especie.PERRO)
                + " | Gatos: " + contarPorEspecie(Especie.GATO)
                + " | Conejos: " + contarPorEspecie(Especie.CONEJO)
                + " | Pájaros: " + contarPorEspecie(Especie.PAJARO)
                + " | Otros: " + contarPorEspecie(Especie.OTRO));

        BigDecimal total = BigDecimal.ZERO;
        for (Visita visita : visitaDAO.findAll()) {
            if (visita.getImporte() != null) {
                total = total.add(visita.getImporte());
            }
        }
        txtTotalFacturado.setText(String.format(Locale.of("es", "ES"), "Total facturado: %,.2f €", total));
    }

    private int contarPorEspecie(Especie especie) {
        int cantidad = 0;
        for (Mascota mascota : mascotaDAO.findAll()) {
            if (mascota.getEspecie() == especie) {
                cantidad++;
            }
        }
        return cantidad;
    }

    @FXML
    public void onDelete(ActionEvent actionEvent) {
        Mascota seleccionada = table.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            Alert aviso = crearAlerta(Alert.AlertType.WARNING, "Eliminar mascota", "Selecciona una mascota de la tabla");
            aviso.showAndWait();
            return;
        }

        Alert confirmacion = crearAlerta(Alert.AlertType.CONFIRMATION, "Eliminar mascota",
                "¿Seguro que deseas eliminar a " + seleccionada.getNombre() + "?");
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            mascotaDAO.deleteById(seleccionada.getId());
            actualizarTabla();
            actualizarTotales();
        }
    }

    private Alert crearAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.initOwner(table.getScene().getWindow());
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.getDialogPane().getStylesheets().addAll(table.getScene().getRoot().getStylesheets());
        return alerta;
    }

    @FXML
    public void onNewRegister(ActionEvent actionEvent) {
        SceneNavigator.navigateToInjection("register_view.fxml", "Nueva mascota");
    }

    @FXML
    public void onDetails(ActionEvent actionEvent) {
        Mascota seleccionada = table.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            Alert aviso = crearAlerta(Alert.AlertType.WARNING, "Detalles de mascota", "Selecciona una mascota de la tabla");
            aviso.showAndWait();
            return;
        }

        AppContext.getInstance().put("mascota", seleccionada);
        SceneNavigator.navigateToInjection("details_view.fxml", "Detalles de mascota");
    }
}
