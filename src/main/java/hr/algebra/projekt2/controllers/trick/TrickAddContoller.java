package hr.algebra.projekt2.controllers.trick;

import hr.algebra.projekt2.moduls.Trick;
import hr.algebra.projekt2.repositories.TrickRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;

import java.util.logging.Logger;

public class TrickAddContoller {
    TrickRepository trickRepository = new TrickRepository();
    Logger logger = Logger.getLogger(TrickAddContoller.class.getName());

    public TextField nameField;

    public void handleAdd() {
        try{
            Trick trick = new Trick();
            trick.setName(nameField.getText());
            trickRepository.add(trick);

            logger.info("Trick added: " + nameField.getText());

            nameField.clear();
            AlertUtil.showMassage("Massage", "Trick added");
        }catch (RuntimeException e){
            AlertUtil.showMassage("Error", "Database error");
        }
    }
}
