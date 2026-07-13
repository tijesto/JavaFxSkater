package hr.algebra.projekt2;

import hr.algebra.projekt2.exceptions.UserNotFoundException;
import hr.algebra.projekt2.moduls.User;
import hr.algebra.projekt2.repositories.UserRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    UserRepository repo = new UserRepository();
    @Override
    public void start(Stage stage) throws IOException {
        try{
            repo.getUserByName("admin");
        } catch (UserNotFoundException e) {
            repo.addUser(new User("admin", "admin", true));
        }
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("fxml/login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }
}
