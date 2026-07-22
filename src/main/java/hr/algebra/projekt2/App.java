package hr.algebra.projekt2;

import hr.algebra.projekt2.enums.Screens;
import hr.algebra.projekt2.exceptions.UserNotFoundException;
import hr.algebra.projekt2.moduls.Backup;
import hr.algebra.projekt2.moduls.Config;
import hr.algebra.projekt2.moduls.User;
import hr.algebra.projekt2.repositories.RestoreRepository;
import hr.algebra.projekt2.repositories.UserRepository;
import hr.algebra.projekt2.utils.LogUtil;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.logging.Logger;

public class App extends Application {
    UserRepository repo = new UserRepository();
    RestoreRepository restoreRepository = new RestoreRepository();
    Config config = Config.getConfig();
    private static final Logger logger = Logger.getLogger(App.class.getName());

    @Override
    public void start(Stage stage) throws IOException {

        LogUtil.setupLogger();

        try{
            repo.getUserByName("admin");
        } catch (UserNotFoundException e) {
            repo.addUser(new User("admin", "admin", true));
        }
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("fxml/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.setWidth(config.getWidth(Screens.Login));
        stage.setHeight(config.getHeight(Screens.Login));
        stage.show();

        try {
            JAXBContext context = JAXBContext.newInstance(Backup.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();
            Backup seeder = (Backup) unmarshaller.unmarshal(new File("Seeder/Seeder.xml"));

            restoreRepository.restoreAllData(seeder);

        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }

        logger.info("Application started.");
    }
}
