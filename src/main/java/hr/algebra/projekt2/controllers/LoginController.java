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

public class LoginController {
    UserRepository userRepository = new UserRepository();
    public static User user = new User();

    public TextField usernameField;
    public PasswordField passwordField;


    public void handelRegistration() {
        try{
            userRepository.getUserByName(usernameField.getText());
        } catch (UserNotFoundException e) {
            userRepository.addUser(new User(usernameField.getText(), passwordField.getText(), false));
            usernameField.clear();
            passwordField.clear();
            AlertUtil.showMassage("Massage", "User added");
        }catch (RuntimeException e){
            AlertUtil.showError("Error", "Database error");
        }
    }

    public void handleLogin() {
        try {
            user = userRepository.getUserByName(usernameField.getText());
            if(Objects.equals(user.getPassword(), passwordField.getText())){
                PrimaryStageUtil.setPrimaryStage((Stage)usernameField.getScene().getWindow());
                SceneUtil.loadScene(App.class.getResource("fxml/skater/view.fxml"), PrimaryStageUtil.getPrimaryStage(Screens.SkaterView), "Skaters");

            }else{
                AlertUtil.showError("Error", "Wrong user name or password");
            }
        } catch (UserNotFoundException e) {
            AlertUtil.showError("Error", "User dose not exist");
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
            AlertUtil.showError("Error" , "Database error");
        }
    }
}
