package game.engine;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Toolkit;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

import game.player.Player;

/**
 * Game.
 *
 * Aquí se inicializa la ventana del juego, esta ereda de Canvas.
 * TODO: Separar Canvas en su propia clase "Window" que herede de JFrame para
 * mover lo que está en Main ??
 */
public class Game extends Canvas {
  static final int W = 320, H = 180, SCALE = 4;
  static final long STEP = 1_000_000_000L / 60; // 60 TPS

  final BufferedImage img = new BufferedImage(W, H, BufferedImage.TYPE_INT_RGB);
  final int[] px = ((DataBufferInt) img.getRaster().getDataBuffer()).getData();

  Player player;
  Input input = new Input();

  public Game() {
    this.player = new Player(100, 50);
    this.setPreferredSize(new Dimension(W * SCALE, H * SCALE));
    this.addKeyListener(input);
  }

  void update() {
    input.update();
    player.update(input);
  }

  void draw() {
    java.util.Arrays.fill(px, 0x1a1a2e);
    for (int j = 0; j < player.ancho; j++)
      for (int i = 0; i < player.alto; i++)
        px[(player.y + j) * W + player.x + i] = player.getPixel(i, j);
  }

  public void run() throws InterruptedException {
    this.createBufferStrategy(2);
    BufferStrategy bs = this.getBufferStrategy();
    long next = System.nanoTime();
    while (true) {
      while (System.nanoTime() >= next) {
        update();
        next += STEP;
      }
      draw();
      Graphics g = bs.getDrawGraphics();
      g.drawImage(img, 0, 0, this.getWidth(), this.getHeight(), null);
      g.dispose();
      bs.show();
      Toolkit.getDefaultToolkit().sync(); // evita tirones en Linux
      Thread.sleep(1);
    }
  }

}
