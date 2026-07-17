package hr.algebra.projekt2;

import hr.algebra.projekt2.exceptions.UserNotFoundException;
import hr.algebra.projekt2.moduls.User;
import hr.algebra.projekt2.repositories.UserRepository;
import hr.algebra.projekt2.utils.DatabaseUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Statement;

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
        /*
        Statement stmt = null;

        try {
            stmt = DatabaseUtil.getConnection().createStatement();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        try {
            stmt.execute("""
                CREATE ALIAS GET_SKATER
                FOR "hr.algebra.projekt2.Procedures.getSkater"
            """);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }*/
    }
}
