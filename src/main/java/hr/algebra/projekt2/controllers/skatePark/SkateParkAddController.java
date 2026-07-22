package hr.algebra.projekt2.controllers.skatePark;

import hr.algebra.projekt2.moduls.SkatePark;
import hr.algebra.projekt2.repositories.SkateParkRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.util.logging.Logger;

public class SkateParkAddController {

    SkateParkRepository skateParkRepository = new SkateParkRepository();
    Logger logger = Logger.getLogger(SkateParkAddController.class.getName());

    public TextField nameField;
    public TextField cityField;

    public void handleAdd() {
        try{
            SkatePark skatePark = new SkatePark();
            skatePark.setName(nameField.getText());
            skatePark.setCity(cityField.getText());
            skateParkRepository.add(skatePark);

            logger.info("Skate park added: " + nameField.getText());

            nameField.clear();
            cityField.clear();
            AlertUtil.showMassage("Massage", "Skate park added");
        }catch (RuntimeException e){
            AlertUtil.showError("Error", "Database error");
        }
    }


}
