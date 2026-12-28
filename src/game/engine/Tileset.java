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

  public String name;
  public int tilewidth, tileheight, tilecount, columns;
  public Tile[] tiles;

  public Tileset(String filePath) {
    try {
      Element root = null;
      root = Utils.loadXML(filePath);

      System.out.println(root.getAttribute("name"));
      NodeList tiles = root.getElementsByTagName("tile");
      for (int i = 0; i < tiles.getLength(); i++) {
        Element t = (Element) tiles.item(i);

        int id = Integer.parseInt(t.getAttribute("id"));
        String tipe = t.getAttribute("type");

        System.out.printf("%d: %s %n", id, tipe);
      }
    } catch (Exception e) {
      System.err.println(e.getMessage());
    }
  }
}
