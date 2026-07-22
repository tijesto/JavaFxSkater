package hr.algebra.projekt2.controllers.skater;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.moduls.Skater;
import hr.algebra.projekt2.repositories.SkaterRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Logger;

public class SkaterDeleteController implements Initializable {
    SkaterRepository skaterRepository = new SkaterRepository();
    Logger logger = Logger.getLogger(SkaterDeleteController.class.getName());

    public ComboBox<String> namesComboBox;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        initializeBox(namesComboBox);
    }

    public void handleDelete() {
        try {
            skaterRepository.deleteById(skaterRepository.getByName(namesComboBox.getValue()).getId());

            logger.info("Skater deleted: " + namesComboBox.getValue());

            namesComboBox.getItems().clear();
            initializeBox(namesComboBox);

            AlertUtil.showMassage("Massage", "Skater deleted");
        } catch (NotFound e) {
            throw new RuntimeException(e);
        }
    }

    private void initializeBox(ComboBox<String> namesComboBox) {
        for(Skater skater : skaterRepository.getAll()){
            namesComboBox.getItems().add(skater.getName());
        }
    }

}
