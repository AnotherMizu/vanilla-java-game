package game.engine;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * Tileset
 *
 * La lista de tiles con sus ids para cargarlos en memoria desde un archivo CSV
 */
public class Tileset {
  /**
   * Tile
   */
  public record Tile(int id, String type) {
  }

  /**
   * ImageData
   */
  public record ImageData(String source, int width, int height) {
  }

  public String name;
  public int tileWidth;
  public int tileHeight;
  public int tileCount;
  public int columns;
  public int rows;
  public Tile[] tiles;
  public ImageData imageData;
  public TileAtlas tileAtlas;

  public Tileset(String filePath) {
    try {
      Element root = Utils.loadXML(filePath);

      this.name = getAtrString(root, "name");
      this.tileWidth = getAtrInteger(root, "tilewidth");
      this.tileHeight = getAtrInteger(root, "tileheight");
      this.tileCount = getAtrInteger(root, "tilecount");
      this.columns = getAtrInteger(root, "columns");
      this.rows = this.tileCount / this.columns;

      NodeList imageNodes = root.getElementsByTagName("image");
      if (imageNodes.getLength() == 0) {
        throw new RuntimeException("Cnat find image node on XML: " + filePath);
      }
      Element image = (Element) imageNodes.item(0);
      this.imageData = new ImageData(
          getAtrString(image, "source"),
          getAtrInteger(image, "width"),
          getAtrInteger(image, "height"));

      this.tileAtlas = new TileAtlas(this);

      NodeList tiles = root.getElementsByTagName("tile");
      for (int i = 0; i < tiles.getLength(); i++) {
        Element t = (Element) tiles.item(i);

        int id = Integer.parseInt(t.getAttribute("id"));
        String tipe = t.getAttribute("type");

        System.out.printf("%d: %s %n", id, tipe);
      }
    } catch (Exception e) {
      throw new RuntimeException("Error loading tileset XML: " + filePath, e);
    }
  }

  public String getAtrString(Element e, String name) {
    String str = e.getAttribute(name);
    if (str == "") {
      throw new RuntimeException("XML atribute empty: " + name);
    }
    return str;
  }

  public int getAtrInteger(Element e, String name) {
    String str = e.getAttribute(name);
    if (str == "") {
      throw new RuntimeException("XML atribute empty: " + name);
    }
    return Integer.parseInt(str);
  }
}
