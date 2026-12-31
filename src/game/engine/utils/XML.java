package game.engine.utils;

import java.io.InputStream;

import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * XML
 *
 * Todo lo necesario para manejar XMLs
 */
public class XML {
  public static Element loadXML(String resourcePath) {
    try (InputStream in = XML.class.getResourceAsStream(resourcePath)) {
      var factory = DocumentBuilderFactory.newInstance();
      factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

      Document doc = factory.newDocumentBuilder().parse(in);
      Element root = doc.getDocumentElement();
      return root;
    } catch (Exception e) {
      throw new RuntimeException("Error al cargar un XML: " + resourcePath, e);
    }
  }

  public static String getString(Element e, String name) {
    String str = e.getAttribute(name);
    if (str == "") {
      throw new RuntimeException("XML atribute empty: " + name);
    }
    return str;
  }

  public static int getInt(Element e, String name) {
    String str = e.getAttribute(name);
    if (str == "") {
      throw new RuntimeException("XML atribute empty: " + name);
    }
    return Integer.parseInt(str);
  }

  public static float getFloat(Element e, String name) {
    String str = e.getAttribute(name);
    if (str == "") {
      throw new RuntimeException("XML atribute empty: " + name);
    }
    return Float.parseFloat(str);
  }
}
