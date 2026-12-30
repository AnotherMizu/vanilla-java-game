package game.engine;

import java.util.ArrayList;
import game.engine.utils.XML;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * TileMap
 *
 * Es un mapa o nivel del juego, se compone de una o varias capas (layers)
 */
public class TileMap {
  public int width;
  public int height;
  public int tilewidth;
  public int tileheight;
  public ArrayList<Layer> layers;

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
      int id,
      String name,
      int width,
      int height,
      ArrayList<Integer> data) {
  }

  public TileMap(String resourcePath) {
    try {
      Element root = XML.loadXML(resourcePath);
      NodeList layerNodes = root.getElementsByTagName("layer");
      ArrayList<Layer> layers = new ArrayList<Layer>();

      for (int i = 0; i < layerNodes.getLength(); i++) {
        Element e = (Element) layerNodes.item(i);
        ArrayList<Integer> data = parseLayerData(parseCSV(e.getTextContent()));
        Layer layer = new Layer(
            XML.getInt(e, "id"),
            XML.getString(e, "name"),
            XML.getInt(e, "width"),
            XML.getInt(e, "height"),
            data);
        layers.add(layer);
      }

      this.width = XML.getInt(root, "width");
      this.height = XML.getInt(root, "height");
      this.tilewidth = XML.getInt(root, "tilewidth");
      this.tileheight = XML.getInt(root, "tileheight");
      this.layers = layers;
    } catch (Exception e) {
      throw new RuntimeException("Error al cargar TimeMap: " + resourcePath, e);
    }
  }

  public static ArrayList<String> parseCSV(String data) {
    ArrayList<String> parsed = new ArrayList<String>();

    data = data.replaceAll("[\\r\\n\\s]", "");
    String[] columns = data.split(",", -1);
    for (String s : columns) {
      parsed.add(s);
    }

    return parsed;
  }

  public static ArrayList<Integer> parseLayerData(ArrayList<String> data) {
    ArrayList<Integer> dataInt = new ArrayList<Integer>();
    for (String s : data) {
      dataInt.add(Integer.parseInt(s) - 1);
    }
    return dataInt;
  }

}
