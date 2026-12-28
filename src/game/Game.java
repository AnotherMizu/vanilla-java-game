package game;

import java.awt.Graphics2D;

import game.engine.KeyHandler;
import game.engine.TileMap;
import game.player.Player;

/**
 * Game
 *
 * Variables globales accesibles por todas las clases.
 * aquí se cargan en memoria todos los assets y se define el ciclo de juego:
 * @update() ... @draw()
 */
public class Game {
  // Screen settings
  public static final int ORIGINAL_TILE_SIZE = 16; // 16x16 tile
  public static final int SCALE = 4;
  public static final int TILE_SIZE = ORIGINAL_TILE_SIZE * SCALE;

  public static final int MAX_SCREEN_COL = 16;
  public static final int MAX_SCREEN_ROW = 12;

  public static final int SCREEN_WIDTH = TILE_SIZE * MAX_SCREEN_COL;
  public static final int SCREEN_HEIGTH = TILE_SIZE * MAX_SCREEN_ROW;

  public static final int FPS = 60;
  public static final double STEP = 1_000_000_000.0 / FPS;

  public KeyHandler keyH;
  public Player player;
  public TileMap level;
  public int currentLevel;

  public Game() {
    this.keyH = new KeyHandler();
    this.level = new TileMap("ass/maps/map_01.tmx");
    this.currentLevel = 0;
    this.player = new Player(10, 100);
  };

  public void update() {
    keyH.update();
    player.update(keyH);
  }

  public void draw(Graphics2D g) {
    g.fillRect(player.x, player.y, TILE_SIZE, TILE_SIZE);
  }
}
