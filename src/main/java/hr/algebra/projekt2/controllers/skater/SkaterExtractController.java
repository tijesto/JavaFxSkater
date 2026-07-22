package hr.algebra.projekt2.controllers.skater;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.moduls.Skater;
import hr.algebra.projekt2.repositories.SkaterRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;

import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ResourceBundle;
import java.util.logging.Logger;

public class SkaterExtractController implements Initializable {
    public ComboBox<String> skatersComboBox;
    SkaterRepository skaterRepository = new SkaterRepository();
    Logger logger = Logger.getLogger(SkaterExtractController.class.getName());

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        for(Skater skater : skaterRepository.getAll()){
            skatersComboBox.getItems().add(skater.getName());
        }
    }

    public void handleExtract() {
        try {
            JAXBContext context = JAXBContext.newInstance(Skater.class);

            Marshaller marshaller = context.createMarshaller();

            marshaller.setProperty(
                    Marshaller.JAXB_FORMATTED_OUTPUT,
                    true
            );

            File file = new File("skater");
            if(!file.exists()){
                file.mkdir();
            }
            File skater = new File(file, skatersComboBox.getValue() + ".xml");

            marshaller.marshal(
                    skaterRepository.getByName(skatersComboBox.getValue()), skater);
            AlertUtil.showMassage("Massage", "Skater extracted");
            logger.info("Skater extracted: " + skatersComboBox.getValue());

        } catch (JAXBException e) {
            AlertUtil.showError("Error", e.getMessage());
            throw new RuntimeException(e);
        } catch (NotFound e) {
            throw new RuntimeException(e);
        }catch (RuntimeException e){
            AlertUtil.showError("Error", "Database error");
        }

    }
}
