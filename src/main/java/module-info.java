module org.example.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;

    requires net.synedra.validatorfx;
    requires java.desktop;

    opens org.example.demo to javafx.fxml;
    exports org.example.demo;
}