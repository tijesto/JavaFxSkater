package hr.algebra.projekt2.utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class SceneUtil {

    private SceneUtil() { }

    public static void loadScene(URL fxmlUrl, Stage stage, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            stage.setScene(new Scene(loader.load()));
            stage.setTitle(title);
        } catch (IOException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException("Ne mogu ucitati FXML: " + fxmlUrl, e);
        }
    }

    public static FXMLLoader loadSceneWithLoader(URL fxmlUrl, Stage stage, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            stage.setScene(new Scene(loader.load()));
            stage.setTitle(title);
            return loader;
        } catch (IOException e) {
            throw new RuntimeException("Ne mogu ucitati FXML: " + fxmlUrl, e);
        }
    }
}
