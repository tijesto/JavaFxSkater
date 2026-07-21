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
    private int width;
    private int hight;
    private String connString;

    public Config(){
        loadData();
    }

    private void loadData() {
        DocumentBuilder builder = null;
        try {
            builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(new File("Config/config.xml"));
            doc.getDocumentElement().normalize();

            NodeList screen = doc.getElementsByTagName("screen").item(0).getChildNodes();
            Node connectionString = doc.getElementsByTagName("connectionString").item(0).getChildNodes().item(0);

            connString = connectionString.getTextContent();


            width = Integer.parseInt(screen.item(1).getTextContent());
            hight = Integer.parseInt(screen.item(3).getTextContent());

        } catch (ParserConfigurationException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SAXException e) {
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
}
