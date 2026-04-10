module com.example.kazi_register_office {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.kazi_register_office to javafx.fxml;
    exports com.example.kazi_register_office;
}