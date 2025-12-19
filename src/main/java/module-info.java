module com.example.battle {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.battle to javafx.fxml;
    exports com.example.battle;
}