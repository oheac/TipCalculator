module oheac.tipcalculator {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens oheac.tipcalculator to javafx.fxml;
    exports oheac.tipcalculator;
}