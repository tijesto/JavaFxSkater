package hr.algebra.projekt2.controllers.run;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.moduls.Run;
import hr.algebra.projekt2.moduls.Skater;
import hr.algebra.projekt2.repositories.RunRepository;
import hr.algebra.projekt2.repositories.SkaterRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.*;
import javafx.scene.text.Text;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class RunAddController implements Initializable {
    RunRepository runRepository = new RunRepository();
    SkaterRepository skaterRepository = new SkaterRepository();
    Logger logger = Logger.getLogger(RunAddController.class.getName());

    List<String> trickList = new ArrayList<>();

    public Label dragLabel;
    public ComboBox<String> skaterComboBox;
    public TextField nameField;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        for(Skater skater : skaterRepository.getAll()){
            skaterComboBox.getItems().add(skater.getName());
        }
    }

    public void handleDragDetection(MouseEvent mouseEvent) {
        Text source = (Text) mouseEvent.getSource();
        Dragboard db = source.startDragAndDrop(TransferMode.MOVE);

        ClipboardContent cb = new ClipboardContent();
        cb.putString(source.getText());

        db.setContent(cb);
    }

    public void handleDragOver(DragEvent dragEvent) {
        if(dragEvent.getDragboard().hasString()){
            dragEvent.acceptTransferModes(TransferMode.MOVE);
        }
    }

    public void handleDragDrop(DragEvent dragEvent) {
        String str = dragEvent.getDragboard().getString();
        trickList.add(str);
        dragLabel.setText(
                trickList.stream()
                        .collect(Collectors.joining(", "))
        );
        dragEvent.consume();
    }

    public void handleAddRun() throws NotFound {
        Run run = new Run();
        run.setName(nameField.getText());
        run.setSkater(skaterRepository.getByName(skaterComboBox.getValue()));
        run.setTricks(trickList.stream()
                .collect(Collectors.joining(", ")));
        try{
            runRepository.add(run);

            logger.info("Added run: " + nameField.getText());

            nameField.clear();
            skaterComboBox.setValue(null);
            dragLabel.setText("Drag here");
            trickList.clear();
            AlertUtil.showMassage("Massage", "Run added");
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
            AlertUtil.showError("Error", "Database error");
        }
    }
}
