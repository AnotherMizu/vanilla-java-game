package game.engine;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import game.engine.utils.XML;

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

  public final String TILE_ATLAS_DIR = "/tilesets";

  public Tileset(String filePath) {
    try {
      Element root = XML.loadXML(filePath);

      this.name = XML.getString(root, "name");
      this.tileWidth = XML.getInt(root, "tilewidth");
      this.tileHeight = XML.getInt(root, "tileheight");
      this.tileCount = XML.getInt(root, "tilecount");
      this.columns = XML.getInt(root, "columns");
      this.rows = this.tileCount / this.columns;

      NodeList imageNodes = root.getElementsByTagName("image");
      if (imageNodes.getLength() == 0) {
        throw new RuntimeException("Cnat find image node on XML: " + filePath);
      }
      Element image = (Element) imageNodes.item(0);
      this.imageData = new ImageData(
          XML.getString(image, "source"),
          XML.getInt(image, "width"),
          XML.getInt(image, "height"));

      this.tileAtlas = new TileAtlas(tileWidth, tileHeight, TILE_ATLAS_DIR + "/" + imageData.source());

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

}
