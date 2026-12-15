package cbustelo.huellas.exameninterfaces;

import cbustelo.huellas.exameninterfaces.common.SceneNavigator;
import cbustelo.huellas.exameninterfaces.data.MascotaDAO;
import cbustelo.huellas.exameninterfaces.data.VisitaDAO;
import cbustelo.huellas.exameninterfaces.models.Especie;
import cbustelo.huellas.exameninterfaces.models.Mascota;
import cbustelo.huellas.exameninterfaces.models.Visita;
import javafx.application.Application;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.time.LocalDate;

public class HelloApplication extends Application {

    private final MascotaDAO mascotaDAO = new MascotaDAO();
    private final VisitaDAO visitaDAO = new VisitaDAO(mascotaDAO);

    @Override
    public void init() {
        cargarDatosEjemplo();
    }

    @Override
    public void start(Stage stage) {
        SceneNavigator.setStage(stage);
        SceneNavigator.setMascotaDAO(mascotaDAO);
        SceneNavigator.setVisitaDAO(visitaDAO);
        SceneNavigator.navigateToInjection("main_view.fxml", "Clínica Huellas");
        stage.show();
    }

    private void cargarDatosEjemplo() {
        Mascota luna = mascotaDAO.save(new Mascota(null, "Luna", Especie.PERRO, LocalDate.of(2020, 5, 14), "Ana García", "600000001"));
        Mascota michi = mascotaDAO.save(new Mascota(null, "Michi", Especie.GATO, LocalDate.of(2021, 9, 2), "Luis Romero", "600000002"));
        Mascota copo = mascotaDAO.save(new Mascota(null, "Copo", Especie.CONEJO, LocalDate.of(2023, 3, 21), "Eva Martín", "600000003"));
        mascotaDAO.save(new Mascota(null, "Kiwi", Especie.PAJARO, LocalDate.of(2024, 1, 10), "Carlos Vega", "600000004"));
        Mascota rocky = mascotaDAO.save(new Mascota(null, "Rocky", Especie.PERRO, LocalDate.of(2018, 11, 30), "Marta Ruiz", "600000005"));
        Mascota nala = mascotaDAO.save(new Mascota(null, "Nala", Especie.GATO, LocalDate.of(2022, 7, 8), "Ana García", "600000001"));
        Mascota tuga = mascotaDAO.save(new Mascota(null, "Tuga", Especie.OTRO, LocalDate.of(2015, 4, 17), "Pablo Sanz", "600000006"));

        visitaDAO.save(new Visita(null, LocalDate.of(2026, 3, 12), "Vacuna", new BigDecimal("35.50"), luna));
        visitaDAO.save(new Visita(null, LocalDate.of(2026, 10, 5), "Limpieza dental", new BigDecimal("60.00"), luna));
        visitaDAO.save(new Visita(null, LocalDate.of(2026, 6, 18), "Revisión", new BigDecimal("45.00"), michi));
        visitaDAO.save(new Visita(null, LocalDate.of(2026, 9, 1), "Corte de uñas", new BigDecimal("28.75"), copo));
        visitaDAO.save(new Visita(null, LocalDate.of(2026, 2, 24), "Radiografía", new BigDecimal("120.00"), rocky));
        visitaDAO.save(new Visita(null, LocalDate.of(2026, 11, 9), "Vacuna", new BigDecimal("35.50"), rocky));
        visitaDAO.save(new Visita(null, LocalDate.of(2026, 7, 30), "Desparasitación", new BigDecimal("40.00"), nala));
        visitaDAO.save(new Visita(null, LocalDate.of(2026, 5, 16), "Revisión", new BigDecimal("30.00"), tuga));
    }
}
