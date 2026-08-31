package hr.algebra.projekt2.controllers.skater;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.repositories.SkaterRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class SkaterSearchController implements Initializable {
    SkaterRepository skaterRepository = new SkaterRepository();

    public TextField idField;
    public TextField nameField;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        nameField.setEditable(false);
    }

    public void handleSearch() {
        try{
            int id = Integer.parseInt(idField.getText());

            if(!skaterRepository.exists(id)){
                AlertUtil.showError("Error", "Skater not found with id = " + id);
            }

            nameField.setText(skaterRepository.getNameById(id));

        } catch (NumberFormatException e){
            AlertUtil.showError("Error", "Enter correct number in id Field");
        } catch (NotFound e) {
            AlertUtil.showError("Error", "Skater not fount with inserted id");
        }
    }
}
