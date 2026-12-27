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
  static final double STEP = 1_000_000_000.0 / FPS; // 60 TPS

  KeyHandler keyH = new KeyHandler();
  Thread gameThread;
  Player player;
  Map map;

  public GamePanel(Map map) {
    this.map = map;
    this.player = new Player(10, 50);
    this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGTH));
    this.setBackground(Color.black);
    this.setDoubleBuffered(true);
    this.addKeyListener(keyH);
    this.setFocusable(true);
    System.out.println(map.layers.toString());
  }

  public void startGameThread() {
    gameThread = new Thread(this);
    gameThread.start();
  }

  @Override
  public void run() {
    double delta = 0;
    long lastTime = System.nanoTime();
    long currentTime;
    long timer = 0;
    int drawCount = 0;

    while (gameThread != null) {
      currentTime = System.nanoTime();
      delta += (currentTime - lastTime) / STEP;
      timer += (currentTime - lastTime);
      lastTime = currentTime;

      if (delta >= 1) {
        update();
        repaint();
        delta--;
        drawCount++;
      } else {
        try {
          long sleepNs = (long) ((1 - delta) * STEP);
          Thread.sleep(sleepNs / 1_000_000, (int) (sleepNs % 1_000_000));
        } catch (Exception e) {
          Thread.currentThread().interrupt();
        }
      }

      if (timer >= 1_000_000_000L) {
        System.out.println("FPS: " + drawCount);
        drawCount = 0;
        timer = 0;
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
