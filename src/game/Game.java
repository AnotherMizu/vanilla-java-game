package game;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import game.engine.KeyHandler;
import game.engine.TileMap;
import game.engine.Tileset;
import game.engine.TileMap.Layer;
import game.player.Player;

/**
 * Game
 *
 * Variables globales accesibles por todas las clases
 * Se cargan en memoria todos los assets y se define el ciclo de juego:
 * @update() ... @draw()
 */
public class Game {
  // Screen settings
  public static final int SCREEN_WIDTH = 400;
  public static final int SCREEN_HEIGTH = 400;

  public static final int FPS = 60;
  public static final double STEP = 1_000_000_000.0 / FPS;

  public KeyHandler keyH;
  public Player player;
  public int currentLevel;
  public Tileset tileset;
  public TileMap level;

  // la imagen final del nivel compuesta por todos los tiles
  public BufferedImage rasterLevel;
  public int rasterWidth;
  public int rasterHeight;

  public Game() {
    // Cargando assets y shiet...
    this.keyH = new KeyHandler();
    this.level = new TileMap("/tilemaps/mapa_de_prueba.tmx");
    this.tileset = new Tileset("/tilesets/tileset_128.xml");
    this.player = new Player();
    this.currentLevel = 0;

    this.rasterLevel = constructRasterLevel();
  };

  // Actualización del estado del juego, aquí van fisicas, colisiones,
  // input del usuario etc..
  public void update() {
    keyH.update(); // Aquí se detectan las teclas que presiona el jugador
    player.update(keyH); // Aquí se actualiza el estado del jugador
  }

  // Dibujar los gráficos, todo lo que tenga que ver mostrar pixeles
  public BufferedImage draw() {
    BufferedImage img = new BufferedImage(rasterWidth, rasterHeight, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g = img.createGraphics();
    g.drawImage(this.rasterLevel, 0, 0, null);
    // dibujar al jugador
    // TODO: que el juagador tenga su propia funcion player.draw(g) para que pueda,
    // hacerse cargo de su sprite
    g.fillRect(player.x, player.y, player.width, player.height);
    g.dispose();
    return img;
  }

  private BufferedImage constructRasterLevel() {
    int mapW = level.width; // 20
    int mapH = level.height; // 15

    int tw = tileset.tileWidth; // 16
    int th = tileset.tileHeight; // 16

    this.rasterWidth = mapW * tw;
    this.rasterHeight = mapH * th;

    BufferedImage img = new BufferedImage(rasterWidth, rasterHeight, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g = img.createGraphics();

    for (int row = 0; row < mapH; row++) {
      for (int col = 0; col < mapW; col++) {
        int i = row * mapW + col;
        int px = col * tw;
        int py = row * th;
        // se dibujan las capas en orden. Esto podría generar bugs si las capas no
        // llegan a estar en el orden correcto saliendo del editor
        for (Layer layer : level.layers) {
          g.drawImage(
              tileset.tileAtlas.getTile(layer.data().get(i)),
              px,
              py,
              tw,
              th,
              null);
        }
        i++;
      }
    }
    g.dispose();
    return img;
  }
}
