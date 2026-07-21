package hr.algebra.projekt2.moduls;

import hr.algebra.projekt2.enums.Screens;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;

public class Config {

    private static Config config;

    private int width;
    private int height;
    private String connString;
    private String userName;
    private String password;

    private Config(){
        loadData();
    }

    public synchronized static Config getConfig(){
        if(config == null){
            config = new Config();
        }
        return config;
    }


    private void loadData() {
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(new File("Config/config.xml"));
            doc.getDocumentElement().normalize();

            NodeList screen = doc.getElementsByTagName("screens").item(0).getChildNodes();
            NodeList database = doc.getElementsByTagName("database").item(0).getChildNodes();

           connString = database.item(1).getTextContent();
           userName= database.item(3).getTextContent();
           password = database.item(5).getTextContent();

           width = Integer.parseInt(screen.item(1).getChildNodes().item(1).getTextContent());
           height = Integer.parseInt(screen.item(1).getChildNodes().item(3).getTextContent());


        } catch (ParserConfigurationException | IOException | SAXException e) {
            throw new RuntimeException(e);
        }
    }

    private void loadScreen(Screens screen) {
        DocumentBuilder builder = null;
        try {
            builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(new File("Config/config.xml"));
            doc.getDocumentElement().normalize();

            NodeList configScreen = doc.getElementsByTagName("screens").item(0).getChildNodes();



            switch(screen){
                case Login:
                    width = Integer.parseInt(configScreen.item(1).getChildNodes().item(1).getTextContent());
                    height = Integer.parseInt(configScreen.item(1).getChildNodes().item(3).getTextContent());
                    break;
                case SkaterView:
                    width = Integer.parseInt(configScreen.item(3).getChildNodes().item(1).getTextContent());
                    height = Integer.parseInt(configScreen.item(3).getChildNodes().item(3).getTextContent());
                    break;
                case RunView:
                    width = Integer.parseInt(configScreen.item(5).getChildNodes().item(1).getTextContent());
                    height = Integer.parseInt(configScreen.item(5).getChildNodes().item(3).getTextContent());
                    break;
            }
        } catch (ParserConfigurationException | IOException | SAXException e) {
            throw new RuntimeException(e);
        }
    }

    public int getWidth(Screens screen) {
        loadScreen(screen);
        return width;
    }

    public int getHeight(Screens screen) {
        loadScreen(screen);
        return height;
    }

    public String getConnString() {
        return connString;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }
}
