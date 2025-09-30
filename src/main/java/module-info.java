module com.example.taller2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.taller2 to javafx.fxml;
    exports com.example.taller2;
}