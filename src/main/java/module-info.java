module com.example.charactersearchapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.charactersearchapp to javafx.fxml;
    exports com.example.charactersearchapp;
}