package game.engine;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class TileAtlas {
  public static final int EMPTY = 0; // esto es 0,0 porque esa casilla esta vacia
  public static final String BASE_DIR = "/tilesets";

  private final int cols;
  private final int rows;
  private final BufferedImage[] tiles;

  // TODO: pasar solo los parametros que necesita uno por uno, en lugar de pasar
  // un Tileset para que sea mas generico y no tener que usar un Tileset para
  // cargar un TileAtlas???
  public TileAtlas(Tileset ts) {
    BufferedImage img = loadAsARGB(BASE_DIR + "/" + ts.imageData.source()); // sirve para traer la imagen
    this.cols = img.getWidth() / ts.tileWidth;
    this.rows = img.getHeight() / ts.tileHeight;
    this.tiles = new BufferedImage[cols * rows];

    for (int ty = 0; ty < rows; ty++) {
      for (int tx = 0; tx < cols; tx++) {
        int id = ty * cols + tx;
        tiles[id] = img.getSubimage(
            tx * ts.tileWidth,
            ty * ts.tileHeight,
            ts.tileWidth,
            ts.tileHeight);
      }
    }
  }

  public BufferedImage getTile(int id) {
    if (id < 0) {
      return null;
    }
    if (id >= tiles.length) {
      throw new IndexOutOfBoundsException(
          "Tile ID fuera de rango: " + id + " (max: " + (tiles.length - 1) + ")");
    }
    return tiles[id];
  }

  public int getTileCount() {
    return tiles.length;
  }

  private BufferedImage loadAsARGB(String path) {
    try (InputStream in = TileAtlas.class.getResourceAsStream(path)) {
      if (in == null) {
        throw new IllegalStateException("No se encontró el atlas en el classpath: " + path);
      }
      BufferedImage raw = ImageIO.read(in);
      if (raw == null) {
        throw new IllegalStateException("El archivo no es una imagen válida: " + path);
      }

      BufferedImage argb = new BufferedImage(
          raw.getWidth(),
          raw.getHeight(),
          BufferedImage.TYPE_INT_ARGB);
      Graphics2D g = argb.createGraphics();
      g.drawImage(raw, 0, 0, null);
      g.dispose();
      return argb;
    } catch (IOException e) {
      throw new RuntimeException("Error leyendo el atlas: " + path, e);
    }
  }
}
