package hr.algebra.projekt2.controllers;

import hr.algebra.projekt2.App;
import hr.algebra.projekt2.enums.Screens;
import hr.algebra.projekt2.utils.PrimaryStageUtil;
import hr.algebra.projekt2.utils.SceneUtil;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Menu;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class MenuController implements Initializable {
    public Menu deleteMenu;
    public Menu addManu;
    public Menu autoAddMenu;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if(LoginController.user.isAdmin()){
            deleteMenu.setVisible(true);
            addManu.setVisible(true);
            autoAddMenu.setVisible(true);
        }else{
            deleteMenu.setVisible(false);
            addManu.setVisible(false);
            autoAddMenu.setVisible(false);
        }
    }

    public void handleViewSkater() {
        SceneUtil.loadScene(App.class.getResource("fxml/skater/view.fxml"), PrimaryStageUtil.getPrimaryStage(Screens.SkaterView), "Skaters");
    }

    public void handelSkaterAdd() {
        loadNewStage("fxml/skater/add.fxml", "Add Skater");
    }

    public void handleTrickAdd() {
        loadNewStage("fxml/trick/add.fxml", "Add Trick");
    }

    public void handelSkaterParkAdd() {
        loadNewStage("fxml/skate_park/add.fxml", "Add Skate Park");
    }

    public void handelBrandAdd() {
        loadNewStage("fxml/brand/add.fxml", "Add Brand");
    }

    public void handelCompetitionAdd() {
        loadNewStage("fxml/competition/add.fxml", "Add Competition");
    }

    public void handleDeleteSkater() {
        loadNewStage("fxml/skater/delete.fxml", "Delete skater");
    }

    public void handleViewRun() {
        SceneUtil.loadScene(App.class.getResource("fxml/run/view.fxml"), PrimaryStageUtil.getPrimaryStage(Screens.RunView), "Runs");
    }

    public void handleAddRun() {
        loadNewStage("fxml/run/add.fxml", "Add Run");
    }

    public void handleDeleteRun() {
        loadNewStage("fxml/run/delete.fxml", "Delete run");
    }

    public void handleDeleteAll() {
        loadNewStage("fxml/deleteAll.fxml", "Delete all");
    }

    public void handleAutoAdd() {
        loadNewStage("fxml/brand/autoAdd.fxml", "Brands auto add");
    }

    public void handleExtractSkater() {
        loadNewStage("fxml/skater/extract.fxml", "Extract skater");
    }

    public void handleBackup() {
        loadNewStage("fxml/backUp.fxml", "Backup");
    }

    public void handleRestore() {
        loadNewStage("fxml/restore.fxml", "Restore data");
    }

    public void handleSearchSkater() {
        loadNewStage("fxml/skater/search.fxml", "Search");
    }

    private void loadNewStage(String path, String title){
        Stage stage = new Stage();
        stage.initModality(Modality.NONE);
        SceneUtil.loadScene(App.class.getResource(path), stage, title);
        stage.show();

    }
}
