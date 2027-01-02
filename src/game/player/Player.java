package game.player;

import java.awt.Graphics;

import game.engine.KeyHandler;
import game.engine.TileMap;
import game.engine.Tileset;

/**
 * Player
 */
public class Player {
  public int x = 20, y = 20, velY = 5, velX = 5;
  public int width = 16, height = 16;
  public boolean enSuelo;
  public int color = 0xffd700;

  public final int FUERZA_SALTO = 20;
  public final int GRAVEDAD_CAIDA = 1;
  public final int GRAVEDAD_SUBIDA = 1;
  public final int VEL_MAX_CAIDA = 10;

  // piso temporal, mientras implementamos las colisiones
  public final int PIXEL_HEIGTH = 16;
  public int floorHeight = 13 * PIXEL_HEIGTH;

  public TileMap tilemap;
  int timer = 0;
  int currentTile = 0;

  public Player(Tileset tileset) {
    this.tilemap = new TileMap("/tilemaps/player.tmx", tileset);
    this.enSuelo = true;
  }

  public void update(KeyHandler input) {
    moverHorizontal(input);
    saltar(input);
    aplicarGravedad(input);
    moverColisionarEnY(input);
    timer++;
  }

  public void draw(Graphics g) {
    g.drawImage(tilemap.getTile(currentTile), x, y, null);

    if (timer > 10) {
      timer = 0;
      if (currentTile == 3) {
        currentTile = 0;
      } else {
        currentTile++;
      }
    }
  }

  public void moverHorizontal(KeyHandler input) {
    if (input.izquierda()) {
      this.x -= this.velX;
    }
    if (input.derecha()) {
      this.x += this.velX;
    }
  }

  public void saltar(KeyHandler input) {
    if (!this.enSuelo) {
      return;
    }

    if (input.saltoPresionado()) {
      this.velY = -FUERZA_SALTO;
      this.enSuelo = false;
    }
  }

  public void aplicarGravedad(KeyHandler input) {
    boolean subiendoConBoton = this.velY < 0 && input.saltoMantenido();
    this.velY += subiendoConBoton ? GRAVEDAD_SUBIDA : GRAVEDAD_CAIDA;
    if (this.velY > VEL_MAX_CAIDA) {
      this.velY = VEL_MAX_CAIDA;
    }
  }

  public void moverColisionarEnY(KeyHandler input) {
    this.y += this.velY;
    if (this.y >= floorHeight) {
      this.y = floorHeight;
      this.enSuelo = true;
      this.velY = 0;
    }
  }
}
