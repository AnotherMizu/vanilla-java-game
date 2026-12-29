package game.engine;

import java.io.InputStream;

import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Utils
 *
 * Funciones genericas que pueden ser útiles para muchas clases
 */
public class Utils {
  public static Element loadXML(String resourcePath) {
    try (InputStream in = Utils.class.getResourceAsStream(resourcePath)) {
      var factory = DocumentBuilderFactory.newInstance();
      factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

      Document doc = factory.newDocumentBuilder().parse(in);
      Element root = doc.getDocumentElement();
      return root;
    } catch (Exception e) {
      throw new RuntimeException("Error al cargar un XML: " + resourcePath, e);
    }
  }
}
