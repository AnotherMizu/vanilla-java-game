package game.engine;

import java.util.ArrayList;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * Tileset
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
      Initialize(filePath);
    } catch (Exception e) {
      System.err.println(e.getMessage());
    }
  }

  public static void Initialize(String filePath) throws Exception {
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
  }
}
