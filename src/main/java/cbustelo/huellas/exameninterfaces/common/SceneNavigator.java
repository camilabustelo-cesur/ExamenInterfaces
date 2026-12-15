package cbustelo.huellas.exameninterfaces.common;

import cbustelo.huellas.exameninterfaces.HelloApplication;
import cbustelo.huellas.exameninterfaces.controllers.DetailsController;
import cbustelo.huellas.exameninterfaces.controllers.MainController;
import cbustelo.huellas.exameninterfaces.controllers.RegisterController;
import cbustelo.huellas.exameninterfaces.controllers.VisitController;
import cbustelo.huellas.exameninterfaces.data.MascotaDAO;
import cbustelo.huellas.exameninterfaces.data.VisitaDAO;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneNavigator {

    private static Stage stage;
    private static MascotaDAO mascotaDAO;
    private static VisitaDAO visitaDAO;

    public static void setStage(Stage stage) {
        SceneNavigator.stage = stage;
    }

    public static void setMascotaDAO(MascotaDAO mascotaDAO) {
        SceneNavigator.mascotaDAO = mascotaDAO;
    }

    public static void setVisitaDAO(VisitaDAO visitaDAO) {
        SceneNavigator.visitaDAO = visitaDAO;
    }

    public static void navigateToInjection(String fxml, String title) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("views/" + fxml));

        fxmlLoader.setControllerFactory(type -> {
            switch (fxml) {
                case "main_view.fxml":     return new MainController(mascotaDAO, visitaDAO);
                case "register_view.fxml": return new RegisterController(mascotaDAO);
                case "details_view.fxml":  return new DetailsController();
                case "visit_view.fxml":    return new VisitController(visitaDAO);
            }
            throw new IllegalArgumentException("Vista no soportada: " + fxml);
        });

        try {
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle(title);
            stage.setScene(scene);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
