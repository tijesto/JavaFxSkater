package hr.algebra.projekt2.utils;

import javafx.scene.control.Alert;

public class AlertUtil {
    private AlertUtil(){}

    public static void showError(String title, String massage){show(Alert.AlertType.ERROR, title, massage);}
    public static void showMassage(String title, String massage) {show(Alert.AlertType.INFORMATION, title, massage);}

    private static void show(Alert.AlertType type, String title, String massage) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(massage);
        alert.showAndWait();
    }

}
