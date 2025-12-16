module org.example.lessonclient {
    requires javafx.controls;
    requires javafx.fxml;

    requires spring.web;

    requires spring.core;
    requires java.desktop;

    opens com.example.client to javafx.fxml;
    exports com.example.client;
}