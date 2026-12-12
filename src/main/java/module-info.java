module cl.duoc.cineticket {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;



    opens cl.duoc.cineticket to javafx.fxml;
    exports cl.duoc.cineticket;
}