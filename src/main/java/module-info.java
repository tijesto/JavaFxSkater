module hr.algebra.projekt2 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.net.http;
    requires com.fasterxml.jackson.core;
    requires com.fasterxml.jackson.databind;
    requires jakarta.xml.bind;
    requires org.glassfish.jaxb.runtime;

    opens hr.algebra.projekt2 to javafx.fxml;
    exports hr.algebra.projekt2;
    exports hr.algebra.projekt2.controllers;
    exports hr.algebra.projekt2.procedures;

    opens hr.algebra.projekt2.controllers to javafx.fxml;
    opens hr.algebra.projekt2.controllers.skater to javafx.fxml;
    opens hr.algebra.projekt2.controllers.brand to javafx.fxml;
    opens hr.algebra.projekt2.controllers.skatePark to javafx.fxml;
    opens hr.algebra.projekt2.controllers.trick to javafx.fxml;
    opens hr.algebra.projekt2.controllers.competition to javafx.fxml;
    opens hr.algebra.projekt2.controllers.run to javafx.fxml;



    opens hr.algebra.projekt2.moduls to javafx.base, jakarta.xml.bind, org.glassfish.jaxb.runtime;

}