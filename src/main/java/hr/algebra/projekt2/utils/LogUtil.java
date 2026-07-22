package hr.algebra.projekt2.utils;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.XMLFormatter;

public class LogUtil {
    public static void setupLogger() throws IOException {

            Logger logger = Logger.getLogger("hr.algebra.projekt2");
            FileHandler fileHandler = new FileHandler("Logs/logs.xml", true);
            fileHandler.setFormatter(new XMLFormatter());

            logger.addHandler(fileHandler);
            logger.setUseParentHandlers(false);
            logger.setLevel(Level.ALL);
    }
}
