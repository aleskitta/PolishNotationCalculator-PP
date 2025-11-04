module org.example.polishnotationcalculatorpp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens org.example.polishnotationcalculatorpp to javafx.fxml;
    exports org.example.polishnotationcalculatorpp;
}