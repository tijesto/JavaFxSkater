package hr.algebra.projekt2.moduls;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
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
    private int hight;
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

            NodeList screen = doc.getElementsByTagName("screen").item(0).getChildNodes();
            NodeList database = doc.getElementsByTagName("database").item(0).getChildNodes();

           connString = database.item(1).getTextContent();
           userName= database.item(3).getTextContent();
           password = database.item(5).getTextContent();

            width = Integer.parseInt(screen.item(1).getTextContent());
            hight = Integer.parseInt(screen.item(3).getTextContent());

        } catch (ParserConfigurationException | IOException | SAXException e) {
            throw new RuntimeException(e);
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHight() {
        return hight;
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
