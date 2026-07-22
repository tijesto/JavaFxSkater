package hr.algebra.projekt2.controllers.brand;

import hr.algebra.projekt2.moduls.Brand;
import hr.algebra.projekt2.repositories.BrandRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Logger;

public class BrandAddController implements Initializable {
    BrandRepository brandRepository = new BrandRepository();
    Logger logger = Logger.getLogger(BrandAddController.class.getName());

    public TextField nameField;
    public ComboBox typeComboBox;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        typeComboBox.getItems().add("daska");
        typeComboBox.getItems().add("trucks");
        typeComboBox.getItems().add("kotaci");
        typeComboBox.getItems().add("obuca");
    }
    public void handleAdd() {
        try{
            Brand brand = new Brand();
            brand.setName(nameField.getText());
            brand.setType(typeComboBox.getValue().toString());
            brandRepository.add(brand);

            logger.info("Added Brand: " + nameField.getText());

            nameField.clear();
            typeComboBox.setValue(null);
            AlertUtil.showMassage("Massage", "Brand Added");
        }catch (RuntimeException e){
            AlertUtil.showError("Error", "Database error");
        }
    }
}
