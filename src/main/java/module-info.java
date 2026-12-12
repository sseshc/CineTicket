module cl.duoc.cineticket {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.cineticket to javafx.fxml;
    opens cl.duoc.cineticket.controller to javafx.fxml;
    opens cl.duoc.cineticket.model to javafx.base;

    exports cl.duoc.cineticket;
    exports cl.duoc.cineticket.controller;
}