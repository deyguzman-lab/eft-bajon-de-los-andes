module cl.duoc.bajondelosandes.eftbajondelosandes {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.bajondelosandes.eftbajondelosandes to javafx.fxml;
    opens cl.duoc.bajondelosandes.eftbajondelosandes.controller to javafx.fxml;
    opens cl.duoc.bajondelosandes.eftbajondelosandes.model to javafx.base;

    exports cl.duoc.bajondelosandes.eftbajondelosandes;
}
