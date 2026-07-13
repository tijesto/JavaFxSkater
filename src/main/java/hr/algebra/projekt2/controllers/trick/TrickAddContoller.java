package hr.algebra.projekt2.controllers.trick;

import hr.algebra.projekt2.moduls.Trick;
import hr.algebra.projekt2.repositories.TrickRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;

public class TrickAddContoller {
    TrickRepository trickRepository = new TrickRepository();

    public TextField nameField;

    public void handleAdd() {
        try{
            Trick trick = new Trick();
            trick.setName(nameField.getText());
            trickRepository.add(trick);
            nameField.clear();
            AlertUtil.showMassage("Massage", "Trick added");
        }catch (RuntimeException e){
            AlertUtil.showMassage("Error", "Database error");
        }
    }
}
