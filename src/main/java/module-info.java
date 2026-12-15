module cl.poo.acordeyvoltaje {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens cl.poo.acordeyvoltaje to javafx.fxml;
    opens cl.poo.acordeyvoltaje.controller to javafx.fxml;
    opens cl.poo.acordeyvoltaje.model to javafx.base;

    exports cl.poo.acordeyvoltaje;
    exports cl.poo.acordeyvoltaje.model;
    exports cl.poo.acordeyvoltaje.dao;
    exports cl.poo.acordeyvoltaje.repository;
    exports repository;
    opens repository to javafx.fxml;
}