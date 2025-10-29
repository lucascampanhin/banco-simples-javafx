module com.lucasbank {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;
    opens com.lucasbank to javafx.fxml, com.google.gson;
    opens com.lucasbank.model to com.google.gson;
    opens com.lucasbank.controllers to javafx.fxml;
    exports com.lucasbank;
}