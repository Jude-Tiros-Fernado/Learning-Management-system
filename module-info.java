module app {
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.controls;
    requires jbcrypt;
    requires jakarta.mail;
    requires jakarta.activation;
    requires java.sql;
    requires java.desktop;


    opens com.JFSoftwere.LMS to javafx.fxml, javafx.graphics, javafx.controls;
    opens com.JFSoftwere.LMS.TableModel to javafx.base;
    exports com.JFSoftwere.LMS.Controller;
}