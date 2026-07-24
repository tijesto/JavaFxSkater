package hr.algebra.projekt2.controllers.skater;

import hr.algebra.projekt2.moduls.*;
import hr.algebra.projekt2.repositories.*;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.time.ZoneId;
import java.util.Date;
import java.util.ResourceBundle;
import java.util.function.Consumer;
import java.util.logging.Logger;

public class SkaterAddController implements Initializable {

    BrandRepository brandRepository = new BrandRepository();
    CompetitionRepository competitionRepository = new CompetitionRepository();
    SkateParkRepository skateParkRepository = new SkateParkRepository();
    TrickRepository trickRepository = new TrickRepository();
    SkaterRepository skaterRepository = new SkaterRepository();
    Logger logger = Logger.getLogger(SkaterAddController.class.getName());

    public ListView<Trick> tricksListView;
    public ListView<SkatePark> skateParksListView;
    public ListView<Brand> brandsListView;
    public ListView<Competition> competitionsListView;
    public TextField nameField;
    public TextField nicknameField;
    public TextField nationalityField;
    public TextField photoField;
    public ComboBox stanceComboBox;
    public DatePicker dateField;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        stanceComboBox.getItems().add("regular");
        stanceComboBox.getItems().add("goofy");

        Consumer<Trick> trickConsumer = trick -> tricksListView.getItems().add(trick);
        Consumer<SkatePark> skateParkConsumer = skatePark -> skateParksListView.getItems().add(skatePark);
        Consumer<Brand> brandConsumer = brand -> brandsListView.getItems().add(brand);
        Consumer<Competition>competitionConsumer = competition -> competitionsListView.getItems().add(competition);

        trickRepository.getAll().stream().
                forEach(trickConsumer);
        tricksListView.getSelectionModel().setSelectionMode(
                SelectionMode.MULTIPLE);

        skateParkRepository.getAll().stream().
                forEach(skateParkConsumer);
        skateParksListView.getSelectionModel().setSelectionMode(
                SelectionMode.MULTIPLE);

        brandRepository.getAll().stream().
                forEach(brandConsumer);
        brandsListView.getSelectionModel().setSelectionMode(
                SelectionMode.MULTIPLE);

        competitionRepository.getAll().stream().
                forEach(competitionConsumer);
        competitionsListView.getSelectionModel().setSelectionMode(
                SelectionMode.MULTIPLE);
    }

    public void handleAdd() {
        Skater skater = new Skater();
        try{

            skater.setName(nameField.getText());
            skater.setNickname(nicknameField.getText());
            skater.setStance(stanceComboBox.getValue().toString());
            skater.setBirthDate(Date.from(
                    dateField.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant()));
            skater.setNationality(nationalityField.getText());
            skater.setPhoto(photoField.getText());
            skater.setTricks(tricksListView.getItems());
            skater.setSkateParks(skateParksListView.getItems());
            skater.setBrands(brandsListView.getItems());
            skater.setCompetitions(competitionsListView.getItems());
            skaterRepository.addSkaterComplete(skater);

            logger.info("Skater added: " + nameField.getText());

            resetFields();

            AlertUtil.showMassage("Massage", "Skater added");

        }catch (RuntimeException e){
            AlertUtil.showError("Error", "Database error");
        }
    }

    private void resetFields() {
        nameField.clear();
        nicknameField.clear();
        stanceComboBox.setValue(null);
        dateField.setValue(null);
        nationalityField.clear();
        photoField.clear();
        tricksListView.getSelectionModel().clearSelection();
        skateParksListView.getSelectionModel().clearSelection();
        brandsListView.getSelectionModel().clearSelection();
        competitionsListView.getSelectionModel().clearSelection();
    }
}
