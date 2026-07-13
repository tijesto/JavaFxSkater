package hr.algebra.projekt2.controllers.skatePark;

import hr.algebra.projekt2.moduls.SkatePark;
import hr.algebra.projekt2.repositories.SkateParkRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class SkateParkAddController {

    SkateParkRepository skateParkRepository = new SkateParkRepository();

    public TextField nameField;
    public TextField cityField;

    public void handleAdd() {
        try{
            SkatePark skatePark = new SkatePark();
            skatePark.setName(nameField.getText());
            skatePark.setCity(cityField.getText());
            skateParkRepository.add(skatePark);
            nameField.clear();
            cityField.clear();
            AlertUtil.showMassage("Massage", "Skate park added");
        }catch (RuntimeException e){
            AlertUtil.showError("Error", "Database error");
        }
    }


}
