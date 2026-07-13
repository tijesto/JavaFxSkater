package hr.algebra.projekt2.utils;

import javafx.stage.Stage;

public class PrimaryStageUtil {
    private PrimaryStageUtil() {}

    private static Stage PrimaryStage;

    public static Stage getPrimaryStage() {
        return PrimaryStage;
    }

    public static void setPrimaryStage(Stage primaryStage) {
        PrimaryStage = primaryStage;
    }
}
