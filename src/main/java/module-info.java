module com.example.physiks {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens com.example.physiks to javafx.fxml;
    exports com.example.physiks;
}