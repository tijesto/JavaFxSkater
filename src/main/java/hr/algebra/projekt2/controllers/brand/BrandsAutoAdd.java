package hr.algebra.projekt2.controllers.brand;

import hr.algebra.projekt2.service.BrandService;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Logger;

public class BrandsAutoAdd implements Initializable {

    private final BrandService loaderService = new BrandService();
    public Button loadButton;
    Logger logger = Logger.getLogger(BrandsAutoAdd.class.getName());

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loaderService.setOnSucceeded(event-> {
            loadButton.setDisable(false);
            AlertUtil.showMassage("Massage", "Brands loaded");
        });
        loaderService.setOnFailed(event->{
            loadButton.setDisable(false);
            AlertUtil.showError("Error", loaderService.getException().getMessage());
        });
    }

    public void handleAutoAdd() {
        loadButton.setDisable(true);

        logger.info("Added brands from outside source");

        loaderService.restart();


    }
}
