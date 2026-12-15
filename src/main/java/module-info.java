module cbustelo.huellas.exameninterfaces {
    requires javafx.controls;
    requires javafx.fxml;

    requires static lombok;
    requires java.sql;
    requires java.naming;
    requires mysql.connector.j;

    opens cbustelo.huellas.exameninterfaces to javafx.fxml;
    opens cbustelo.huellas.exameninterfaces.controllers to javafx.fxml;
    exports cbustelo.huellas.exameninterfaces;
}