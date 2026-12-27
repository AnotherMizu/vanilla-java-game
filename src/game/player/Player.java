package game.player;

import java.util.Arrays;

import game.engine.KeyHandler;

/**
 * Player
 */
public class Player {
  public int x, y, velY, velX;
  public int ancho = 16, alto = 16;
  public boolean enSuelo;
  public int color = 0xffd700;
  public int[] pixels;

  public final int FUERZA_SALTO = 10;
  public final int GRAVEDAD_CAIDA = 1;
  public final int GRAVEDAD_SUBIDA = 1;
  public final int VEL_MAX_CAIDA = 1;

  public Player(int x, int y) {
    this.x = x;
    this.y = y;
    pixels = new int[ancho * alto];
    this.enSuelo = true;
    Arrays.fill(this.pixels, this.color);
  }

  public void update(KeyHandler input) {
    moverHorizontal(input);
    saltar(input);
    aplicarGravedad(input);
    moverColisionarEnY(input);
  }

  public int getPixel(int x, int y) {
    return this.pixels[y * this.ancho + x];
  }

  public void moverHorizontal(KeyHandler input) {
    if (input.izquierda()) {
      this.x--;
    }
    if (input.derecha()) {
      this.x++;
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
    if (this.y >= 100) {
      this.y = 100;
      this.enSuelo = true;
      this.velY = 0;
    }
  }
}
