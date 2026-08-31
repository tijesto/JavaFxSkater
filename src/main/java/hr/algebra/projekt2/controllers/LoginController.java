package hr.algebra.projekt2.controllers;

import hr.algebra.projekt2.App;
import hr.algebra.projekt2.enums.Screens;
import hr.algebra.projekt2.exceptions.UserNotFoundException;
import hr.algebra.projekt2.moduls.User;
import hr.algebra.projekt2.repositories.UserRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import hr.algebra.projekt2.utils.PrimaryStageUtil;
import hr.algebra.projekt2.utils.SceneUtil;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.logging.Logger;

public class LoginController {
    UserRepository userRepository = new UserRepository();
    Logger logger = Logger.getLogger(LoginController.class.getName());
    public static User user = new User();

    public TextField usernameField;
    public PasswordField passwordField;


    public void handelRegistration() {
        try{
            userRepository.getUserByName(usernameField.getText());
            AlertUtil.showError("Error", "User already exists");
        } catch (UserNotFoundException e) {
            userRepository.addUser(new User(usernameField.getText(), passwordField.getText(), false));

            logger.info("New user created: " + usernameField.getText());

            usernameField.clear();
            passwordField.clear();
            AlertUtil.showMassage("Massage", "User added");
        }catch (RuntimeException e){
            AlertUtil.showError("Error", "Database error");
        }
    }

    public void handleLogin() {
        Predicate<User> correctPassword = u -> Objects.equals(u.getPassword(), passwordField.getText());

        try {
            Optional<User> optionalUser = userRepository.getUserByNameOptional(usernameField.getText());

            optionalUser
                .filter(correctPassword)
                .ifPresentOrElse(
                        u -> {
                            user = u;
                            PrimaryStageUtil.setPrimaryStage((Stage) usernameField.getScene().getWindow());
                            SceneUtil.loadScene(App.class.getResource("fxml/skater/view.fxml"), PrimaryStageUtil.getPrimaryStage(Screens.SkaterView), "Skaters");
                            logger.info("User " + usernameField.getText() + " has successfully logged in");
                            },
                        () -> {
                            AlertUtil.showError("Error", "Wrong username or password");
                            logger.warning("Login attempt fail. Username entered: " + usernameField.getText());
                        });
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
            AlertUtil.showError("Error" , "Database error");
        }
    }
}
