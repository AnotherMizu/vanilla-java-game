package game;

import java.awt.Graphics2D;

import game.engine.KeyHandler;
import game.engine.TileMap;
import game.engine.Tileset;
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
  public int currentLevel;
  public Tileset tileset;

  public TileMap level;

  public Game() {
    this.keyH = new KeyHandler();
    this.level = new TileMap("/tilemaps/mapa_de_prueba.tmx");
    this.tileset = new Tileset("/tilesets/tileset_128.xml");
    this.currentLevel = 0;
    this.player = new Player(10, 100);

    System.out.println(level.layers.get(1).data().toString());
  };

  public void update() {
    keyH.update();
    player.update(keyH);
  }

  public void draw(Graphics2D g) {
    int i = 0;
    for (int x = 0; x < level.width; x++) {
      for (int y = 0; y < level.height; y++) {
        g.drawImage(
            tileset.tileAtlas.getTile(level.layers.get(0).data().get(i)),
            x * tileset.tileWidth * SCALE,
            y * tileset.tileHeight * SCALE,
            tileset.tileWidth * SCALE,
            tileset.tileHeight * SCALE,
            null);
        g.drawImage(
            tileset.tileAtlas.getTile(level.layers.get(1).data().get(i)),
            x * tileset.tileWidth * SCALE,
            y * tileset.tileHeight * SCALE,
            tileset.tileWidth * SCALE,
            tileset.tileHeight * SCALE,
            null);
        i++;
      }
    }
    g.fillRect(player.x, player.y, TILE_SIZE, TILE_SIZE);
  }
}
