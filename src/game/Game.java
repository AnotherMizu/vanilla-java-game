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
  public static final int SCREEN_WIDTH = 1050;
  public static final int SCREEN_HEIGTH = 800;

  public static final int FPS = 60;
  public static final double STEP = 1_000_000_000.0 / FPS;

  public KeyHandler keyH;
  public Player player;
  public int currentLevel;
  public Tileset tileset;
  public TileMap tilemap;

  public BufferedImage rasterLevel;

  public Game() {
    // Cargando assets y shiet...
    this.keyH = new KeyHandler();
    this.tileset = new Tileset("/tilesets/tileset_128.xml");
    this.tilemap = new TileMap("/tilemaps/mapa_de_prueba.tmx", this.tileset);
    this.player = new Player();
    this.currentLevel = 0;

    this.rasterLevel = tilemap.rasterMap();
  };

  // Actualización del estado del juego, aquí van fisicas, colisiones,
  // input del usuario etc..
  public void update() {
    keyH.update(); // Aquí se detectan las teclas que presiona el jugador
    player.update(keyH); // Aquí se actualiza el estado del jugador
  }

  // Dibujar los gráficos, todo lo que tenga que ver mostrar pixeles
  public BufferedImage draw() {
    BufferedImage img = new BufferedImage(tilemap.pixelWidth, tilemap.pixelHeight, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g = img.createGraphics();
    g.drawImage(this.rasterLevel, 0, 0, null);
    // TODO: que el juagador tenga su propia funcion player.draw(g) para que pueda,
    // hacerse cargo de su sprite
    g.fillRect(player.x, player.y, player.width, player.height);
    g.dispose();
    return img;
  }

}
