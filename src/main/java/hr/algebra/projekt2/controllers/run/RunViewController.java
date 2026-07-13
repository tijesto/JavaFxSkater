package hr.algebra.projekt2.controllers.run;

import hr.algebra.projekt2.moduls.Run;
import hr.algebra.projekt2.moduls.Skater;
import hr.algebra.projekt2.repositories.RunRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class RunViewController implements Initializable {
    public TableView tableView;
    RunRepository runRepository = new RunRepository();

    public TableColumn skaterCol;
    public TableColumn nameCol;
    public TableColumn tricksCol;
    public TableColumn dateCol;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        skaterCol.setCellValueFactory(new PropertyValueFactory<>("skater"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        tricksCol.setCellValueFactory(new PropertyValueFactory<>("tricks"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));

        loadData();
    }

    private void loadData() {
        ObservableList<Run> observableRun = FXCollections.observableArrayList(runRepository.getAll());

        tableView.setItems(observableRun);
    }
}
