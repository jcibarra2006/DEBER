module com.proyects.deber {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.proyects.deber to javafx.fxml;
    exports com.proyects.deber;
}
