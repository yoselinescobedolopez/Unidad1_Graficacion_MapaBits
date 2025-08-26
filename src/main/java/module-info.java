module com.yoselinsystems.mapas {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;

    opens com.yoselinsystems.mapas to javafx.fxml;
    exports com.yoselinsystems.mapas;
}