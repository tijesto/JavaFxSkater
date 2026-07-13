package hr.algebra.projekt2.controllers.skater;

import hr.algebra.projekt2.moduls.*;
import hr.algebra.projekt2.repositories.SkaterRepository;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class SkaterViewController implements Initializable {
    @FXML
    public TableColumn<Skater, String> nameCol;
    @FXML
    public TableColumn<Skater, String> nicknameCol;
    @FXML
    public TableColumn<Skater, String> stanceCol;
    @FXML
    public TableColumn<Skater, Date> birthDateCol;
    @FXML
    public TableColumn<Skater, String> nationalityCol;
    @FXML
    public TableColumn<Skater, String> photoCol;
    @FXML
    public TableColumn<Skater, String> tricksCol;
    @FXML
    public TableColumn<Skater, String> skateParksCol;
    @FXML
    public TableColumn<Skater, String> brandsCol;
    @FXML
    public TableColumn<Skater, String> competitionsCol;
    @FXML
    public TableView<Skater> tableView;
    @FXML
    public TextField searchField;

    SkaterRepository skaterRepository = new SkaterRepository();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nicknameCol.setCellValueFactory(new PropertyValueFactory<>("nickname"));
        stanceCol.setCellValueFactory(new PropertyValueFactory<>("stance"));
        birthDateCol.setCellValueFactory(new PropertyValueFactory<>("birthDate"));
        nationalityCol.setCellValueFactory(new PropertyValueFactory<>("nationality"));
        photoCol.setCellValueFactory(new PropertyValueFactory<>("photo"));
        tricksCol.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getTricks().stream().
                        map(Trick::getName).
                        collect(Collectors.joining(", "))
        ));
        skateParksCol.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getSkateParks().stream()
                        .map(SkatePark::getName)
                        .collect(Collectors.joining(", "))
        ));
        brandsCol.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getBrands().stream()
                        .map(Brand::getName)
                        .collect(Collectors.joining(", "))
        ));
        competitionsCol.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getCompetitions().stream()
                        .map(Competition::getName)
                        .collect(Collectors.joining(", "))
        ));
        loadData();

    }

    private void loadData() {
        ObservableList<Skater> observableSkater = FXCollections.observableArrayList(skaterRepository.getAll());

        FilteredList<Skater> filtered = new FilteredList<>(observableSkater, p -> true);

        SortedList<Skater> sorted = new SortedList<>(filtered);
        sorted.comparatorProperty().bind(tableView.comparatorProperty());

        tableView.setItems(sorted);

        searchField
                .textProperty()
                .addListener((observable, oldValue, newValue) -> {
                    filtered.setPredicate(Skater -> {
                        if(newValue == null || newValue.isBlank()){
                            return true;
                        }
                        String lower = newValue.toLowerCase();
                        return Skater.getName().toLowerCase().contains(lower);
                    });
                });
    }

}
