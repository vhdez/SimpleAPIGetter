module com.example.simpleapigetter {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;


    opens com.example.simpleapigetter to javafx.fxml;
    exports com.example.simpleapigetter;
}