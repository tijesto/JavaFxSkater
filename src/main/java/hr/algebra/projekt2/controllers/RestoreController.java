package hr.algebra.projekt2.controllers;

import hr.algebra.projekt2.moduls.Backup;
import hr.algebra.projekt2.repositories.DeleteAllRepository;
import hr.algebra.projekt2.repositories.RestoreRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import javafx.event.ActionEvent;

import java.io.File;
import java.util.logging.Logger;

public class RestoreController {
    RestoreRepository restoreRepository = new RestoreRepository();
    DeleteAllRepository deleteAllRepository = new DeleteAllRepository();
    Logger logger = Logger.getLogger(RestoreController.class.getName());

    public void handleRestore() {
        try {
            JAXBContext context = JAXBContext.newInstance(Backup.class);

            Unmarshaller unmarshaller = context.createUnmarshaller();

            Backup backup = (Backup) unmarshaller.unmarshal(new File("Backup/Backup.xml"));

            deleteAllRepository.delete();

            restoreRepository.restoreAllData(backup);

            AlertUtil.showMassage("Massage", "Data restored");
            logger.info("Data restored from backup");
        } catch (JAXBException e) {
            AlertUtil.showError("Error", e.getMessage());
            throw new RuntimeException(e);
        } catch (RuntimeException e){
            AlertUtil.showError("Error", "Database problem: " + e.getMessage());
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
