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
  public static final int SCALE = 2;
  public static final int TILE_SIZE = ORIGINAL_TILE_SIZE * SCALE;

  public static final int MAX_SCREEN_COL = 20;
  public static final int MAX_SCREEN_ROW = 15;

  // TODO: no me gusta mucho que esto esté definido por filas y columnas, tal vez
  // dejar que la ventana sea de cualquier tamaño y aumentar la SCALE para que
  // coincida??
  public static final int SCREEN_WIDTH = TILE_SIZE * MAX_SCREEN_COL + 100;
  public static final int SCREEN_HEIGTH = TILE_SIZE * MAX_SCREEN_ROW + 100;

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
    int mapW = level.width;
    int mapH = level.height;
    int tw = tileset.tileWidth * SCALE;
    int th = tileset.tileHeight * SCALE;

    for (int row = 0; row < mapH; row++) {
      for (int col = 0; col < mapW; col++) {
        int i = row * mapW + col;
        int px = col * tw;
        int py = row * th;
        g.drawImage(
            tileset.tileAtlas.getTile(level.layers.get(0).data().get(i)),
            px,
            py,
            tileset.tileWidth * SCALE,
            tileset.tileHeight * SCALE,
            null);
        g.drawImage(
            tileset.tileAtlas.getTile(level.layers.get(1).data().get(i)),
            px,
            py,
            tileset.tileWidth * SCALE,
            tileset.tileHeight * SCALE,
            null);
        i++;
      }
    }
    g.fillRect(player.x, player.y, TILE_SIZE, TILE_SIZE);
  }
}
