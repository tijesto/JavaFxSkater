package hr.algebra.projekt2.utils;

import hr.algebra.projekt2.enums.Screens;
import hr.algebra.projekt2.moduls.Config;
import javafx.stage.Stage;

public class PrimaryStageUtil {
    private static Config config = Config.getConfig();

    private PrimaryStageUtil() {}

    private static Stage PrimaryStage;

    public static Stage getPrimaryStage(Screens screen) {
        PrimaryStage.setHeight(config.getHeight(screen));
        PrimaryStage.setWidth(config.getWidth(screen));
        return PrimaryStage;
    }

    public static void setPrimaryStage(Stage primaryStage) {
        PrimaryStage = primaryStage;
    }
}
