package game;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import game.engine.KeyHandler;
import game.engine.Tileset;
import game.player.Player;
import game.engine.Level;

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

  public Level level;

  public Game() {
    this.keyH = new KeyHandler();

    // Cargando assets y shiet...
    this.tileset = new Tileset("/tilesets/global.xml");
    this.player = new Player(tileset);
    this.level = new Level(tileset, 1);

    this.currentLevel = 0;
  };

  // Actualización del estado del juego, aquí van fisicas, colisiones,
  // input del usuario etc..
  public void update() {
    keyH.update(); // Aquí se detectan las teclas que presiona el jugador
    player.update(keyH); // Aquí se actualiza el estado del jugador
  }

  // Dibujar los gráficos, todo lo que tenga que ver mostrar pixeles
  public BufferedImage draw() {
    BufferedImage img = new BufferedImage(level.tilemap.pixelWidth, level.tilemap.pixelHeight,
        BufferedImage.TYPE_INT_ARGB);
    Graphics2D g = img.createGraphics();
    level.draw(g);
    player.draw(g);
    g.dispose();
    return img;
  }

}
