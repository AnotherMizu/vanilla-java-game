package game.engine;

import java.io.File;

import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Utils
 *
 * Funciones genericas que pueden ser útiles para muchas clases
 */
public class Utils {
  public static Element loadXML(String filePath) throws Exception {
    var factory = DocumentBuilderFactory.newInstance();
    factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

    Document doc = factory.newDocumentBuilder().parse(new File(filePath));
    Element root = doc.getDocumentElement();
    return root;
  }
}
