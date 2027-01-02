package game.engine;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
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
  public int width; // cuántos tiles de ancho
  public int height; // cuántos tiles de alto
  public int tileWidth; // ancho en pixeles de cada tile
  public int tileHeight; // alto en pixeles de cada tile
  public int pixelWidth; // width * tilewidth
  public int pixelHeight; // height * tileheight
  public Tileset tileset;
  public ArrayList<Layer> layers;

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

  public TileMap(String resourcePath, Tileset tileset) {
    this.tileset = tileset;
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
      this.tileWidth = XML.getInt(root, "tilewidth");
      this.tileHeight = XML.getInt(root, "tileheight");
      this.pixelWidth = this.width * this.tileWidth;
      this.pixelHeight = this.height * this.tileHeight;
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

  public BufferedImage rasterMap() {
    BufferedImage img = new BufferedImage(pixelWidth, pixelHeight, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g = img.createGraphics();

    for (int row = 0; row < height; row++) {
      for (int col = 0; col < width; col++) {
        int i = row * width + col;
        int px = col * tileWidth;
        int py = row * tileHeight;
        // se dibujan las capas en orden. Esto podría generar bugs si las capas no
        // llegan a estar en el orden correcto saliendo del editor
        for (Layer layer : this.layers) {
          g.drawImage(
              tileset.tileAtlas.getTile(layer.data().get(i)),
              px,
              py,
              tileWidth,
              tileHeight,
              null);
        }
        i++;
      }
    }
    g.dispose();
    return img;
  }

  public BufferedImage getTile(int id) {
    return this.tileset.tileAtlas.getTile(layers.getFirst().data().get(id));
  }

}
