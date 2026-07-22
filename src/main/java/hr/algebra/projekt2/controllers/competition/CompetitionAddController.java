package hr.algebra.projekt2.controllers.competition;

import hr.algebra.projekt2.moduls.Competition;
import hr.algebra.projekt2.repositories.CompetitionRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.time.ZoneId;
import java.util.Date;
import java.util.logging.Logger;

public class CompetitionAddController {
    CompetitionRepository competitionRepository = new CompetitionRepository();
    Logger logger = Logger.getLogger(CompetitionAddController.class.getName());

    public TextField nameField;
    public TextField locationField;
    public DatePicker dateField;

    public void handleAdd() {
        try{
            Competition competition = new Competition();
            competition.setLocation(locationField.getText());
            competition.setName(nameField.getText());
            competition.setDate(Date.from(
                    dateField.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant()));
            competitionRepository.add(competition);

            logger.info("Added competition: " + nameField.getText());

            locationField.clear();
            nameField.clear();
            dateField.setValue(null);

            AlertUtil.showMassage("Massage", "Competition added");

        }catch (RuntimeException e){
            AlertUtil.showError("Error", "Database error");
        }
    }
}
