package game.engine;

import java.io.File;
import java.util.ArrayList;

import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * Map
 */
public class Map {
  public int width;
  public int height;
  public int tilewidth;
  public int tileheight;
  public Layer[] layers;

  /**
   * Tileset
   */
  public record Tileset(
      int columns,
      int tileheight,
      int tilecount,
      String image) {
  }

  /**
   * Layer
   */
  public record Layer(
      String name,
      int width,
      int height,
      ArrayList<Integer> data) {
  }

  public Map(String mapPath) {
    try {
      Initialize(mapPath);
    } catch (Exception e) {
      System.err.println(e.getMessage());
    }
  }

  public void Initialize(String mapPath) throws Exception {
    Element root = loadXML(mapPath);
    NodeList layerNodes = root.getElementsByTagName("layer");
    Layer[] layers = new Layer[layerNodes.getLength()];

    for (int i = 0; i < layers.length; i++) {
      Element e = (Element) layerNodes.item(i);
      ArrayList<Integer> data = parseLayerData(parseCSV(e.getTextContent()));
      Layer layer = new Layer(
          e.getAttribute("name"),
          Integer.parseInt(e.getAttribute("width")),
          Integer.parseInt(e.getAttribute("height")),
          data);
      layers[i] = layer;
    }

    this.width = Integer.parseInt(root.getAttribute("width"));
    this.height = Integer.parseInt(root.getAttribute("height"));
    this.tilewidth = Integer.parseInt(root.getAttribute("tilewidth"));
    this.tileheight = Integer.parseInt(root.getAttribute("tileheight"));
    this.layers = layers;
  }

  public static ArrayList<String> parseCSV(String data) {
    ArrayList<String> parsed = new ArrayList<String>();

    data = data.replaceAll("[\\r\\n\\s]", "");
    String[] columns = data.split(",", -1);
    for (String s : columns) {
      parsed.add(s);
    }

    System.out.println(parsed.toString());
    return parsed;
  }

  public static ArrayList<Integer> parseLayerData(ArrayList<String> data) {
    ArrayList<Integer> dataInt = new ArrayList<Integer>();
    for (String s : data) {
      dataInt.add(Integer.parseInt(s));
    }
    return dataInt;
  }

  public static Element loadXML(String filePath) throws Exception {
    var factory = DocumentBuilderFactory.newInstance();
    factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

    Document doc = factory.newDocumentBuilder().parse(new File(filePath));
    Element root = doc.getDocumentElement();
    return root;
  }

  // public static void loadTileset() {
  // Element root = null;
  // try {
  // root = loadXML("ass/tiles.xml");
  // } catch (Exception e) {
  // System.out.println(e);
  // return;
  // }
  //
  // System.out.println(root.getAttribute("name"));
  // NodeList tiles = root.getElementsByTagName("tile");
  // for (int i = 0; i < tiles.getLength(); i++) {
  // Element t = (Element) tiles.item(i);
  //
  // int id = Integer.parseInt(t.getAttribute("id"));
  // String tipe = t.getAttribute("type");
  //
  // System.out.printf("%d: %s %n", id, tipe);
  // }
  // }

}
