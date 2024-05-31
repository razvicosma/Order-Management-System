module com.example.ordersmanagement {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires com.almasb.fxgl.all;
    requires java.sql;
    requires java.desktop;

    opens com.example.ordersmanagement to javafx.fxml;
    opens com.example.ordersmanagement.model to javafx.base;
    exports com.example.ordersmanagement;
    exports com.example.ordersmanagement.presentation;
    opens com.example.ordersmanagement.presentation to javafx.fxml;
}