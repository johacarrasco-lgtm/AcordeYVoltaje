module cl.poo.acordeyvoltaje {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.poo.acordeyvoltaje to javafx.fxml;
    exports cl.poo.acordeyvoltaje;
}