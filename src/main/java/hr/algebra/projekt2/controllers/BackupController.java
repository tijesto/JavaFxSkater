package hr.algebra.projekt2.controllers;

import hr.algebra.projekt2.exceptions.NotFound;
import hr.algebra.projekt2.moduls.Backup;
import hr.algebra.projekt2.moduls.SkatePark;
import hr.algebra.projekt2.moduls.Skater;
import hr.algebra.projekt2.moduls.Trick;
import hr.algebra.projekt2.repositories.*;
import hr.algebra.projekt2.utils.AlertUtil;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import javafx.event.ActionEvent;

import java.io.File;
import java.util.logging.Logger;

public class BackupController {
    SkaterRepository skaterRepository = new SkaterRepository();
    RunRepository runRepository = new RunRepository();
    UserRepository userRepository = new UserRepository();
    BrandRepository brandRepository = new BrandRepository();
    CompetitionRepository competitionRepository = new CompetitionRepository();
    SkateParkRepository skateParkRepository = new SkateParkRepository();
    TrickRepository trickRepository = new TrickRepository();
    Logger logger = Logger.getLogger(BackupController.class.getName());

    public void handleBackup() {
        try{

            JAXBContext context = JAXBContext.newInstance(Backup.class);

            Marshaller marshaller = context.createMarshaller();

            marshaller.setProperty(
                    Marshaller.JAXB_FORMATTED_OUTPUT,
                    true
            );
            File file = new File("Backup");
            if(!file.exists()){
                file.mkdir();
            }
            File backupFile = new File(file, "Backup.xml");

            Backup backup = new Backup(skaterRepository.getAll(), runRepository.getAll(), userRepository.getAll(),
                    brandRepository.getAll(), competitionRepository.getAll(), trickRepository.getAll(),
                    skateParkRepository.getAll());

            marshaller.marshal(backup, backupFile);

            AlertUtil.showMassage("Massage", "Skater extracted");
            logger.info("Backup created");

        }catch (JAXBException e) {
            AlertUtil.showError("Error", e.getMessage());
            throw new RuntimeException(e);
        }catch (RuntimeException e){
            AlertUtil.showError("Error", "Database error");
            }
    }
}
