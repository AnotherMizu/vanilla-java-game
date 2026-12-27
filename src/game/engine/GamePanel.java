package game.engine;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import game.player.Player;

/**
 * GamePanel
 *
 * Aquí se inicializa la ventana del juego.
 */
public class GamePanel extends JPanel implements Runnable {
  // Screen settings
  static final int ORIGINAL_TILE_SIZE = 16; // 16x16 tile
  static final int SCALE = 4;
  static final int TILE_SIZE = ORIGINAL_TILE_SIZE * SCALE;

  static final int MAX_SCREEN_COL = 16;
  static final int MAX_SCREEN_ROW = 12;

  static final int SCREEN_WIDTH = TILE_SIZE * MAX_SCREEN_COL;
  static final int SCREEN_HEIGTH = TILE_SIZE * MAX_SCREEN_ROW;

  static final int FPS = 60;
  static final long STEP = 1_000_000_000L / FPS; // 60 TPS

  KeyHandler keyH = new KeyHandler();
  Thread gameThread;
  Player player;

  public GamePanel() {
    this.player = new Player(10, 50);
    this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGTH));
    this.setBackground(Color.black);
    this.setDoubleBuffered(true);
    this.addKeyListener(keyH);
    this.setFocusable(true);
    this.requestFocusInWindow();
  }

  public void startGameThread() {
    gameThread = new Thread(this);
    gameThread.start();
  }

  @Override
  public void run() {
    double nextDrawTime = System.nanoTime() + STEP;
    while (gameThread != null) {
      update();
      repaint();

      double remainingTime = nextDrawTime - System.nanoTime();
      remainingTime = remainingTime / 1_000_000_000L;
      if (remainingTime < 0) {
        remainingTime = 0;
      }

      try {
        Thread.sleep((long) remainingTime);
        nextDrawTime += STEP;
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
  }

  public void update() {
    keyH.update();
    player.update(keyH);
  }

  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g;
    g2.setColor(Color.white);
    g2.fillRect(player.x, player.y, TILE_SIZE, TILE_SIZE);
    g2.dispose();
  }
}
