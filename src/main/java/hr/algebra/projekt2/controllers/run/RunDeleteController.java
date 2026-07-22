package hr.algebra.projekt2.controllers.run;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.moduls.Run;
import hr.algebra.projekt2.repositories.RunRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Logger;

public class RunDeleteController implements Initializable {
    RunRepository runRepository = new RunRepository();
    Logger logger = Logger.getLogger(RunDeleteController.class.getName());

    public ComboBox<String> nameComboBox;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initializeComboBox(nameComboBox);
    }

    public void handleDelete() throws NotFound {
        try{
            runRepository.deleteById(runRepository.getByName(nameComboBox.getValue()).getId());
            AlertUtil.showMassage("Massage", "Run deleted");
            logger.info("Deleted run: " + nameComboBox.getValue());
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
            AlertUtil.showError("Error", "Database error");
        }
        nameComboBox.getItems().clear();
        initializeComboBox(nameComboBox);
    }

    private void initializeComboBox(ComboBox<String> nameComboBox) {
        for(Run run : runRepository.getAll()){
            nameComboBox.getItems().add(run.getName());
        }
    }
}
