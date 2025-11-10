module matrixproject
{
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens application to javafx.fxml;
    opens controller to javafx.fxml;
    opens classes to javafx.fxml;

    exports application;
    exports controller;
    exports classes;
}