module com.example.finalexamdylangibbons {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.finalexamdylangibbons to javafx.fxml;
    exports com.example.finalexamdylangibbons;
}