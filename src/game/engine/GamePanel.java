package game.engine;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import game.Game;

/**
 * GamePanel
 *
 * Inicializa la ventana donde se dibuja el juego y maneja el loop del tiempo
 * se asegura que todo se dibuje cada Game.FPS (60 FPS)
 */
public class GamePanel extends JPanel implements Runnable {
  Thread gameThread;

  Game game;
  int fps;

  public GamePanel(Game game) {
    this.game = game;

    this.setPreferredSize(new Dimension(Game.SCREEN_WIDTH, Game.SCREEN_HEIGTH));
    this.setBackground(Color.black);
    this.setDoubleBuffered(true);
    this.addKeyListener(game.keyH);
    this.setFocusable(true);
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
      delta += (currentTime - lastTime) / Game.STEP;
      timer += (currentTime - lastTime);
      lastTime = currentTime;

      if (delta >= 1) {
        game.update();
        this.repaint();
        delta--;
        drawCount++;
      } else {
        try {
          long sleepNs = (long) ((1 - delta) * Game.STEP);
          Thread.sleep(sleepNs / 1_000_000, (int) (sleepNs % 1_000_000));
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
        }
      }

      if (timer >= 1_000_000_000L) {
        this.fps = drawCount;
        drawCount = 0;
        timer = 0;
      }
    }
  }

  @Override
  public void paintComponent(Graphics g) {
    int scale = Math.min(this.getWidth() / 20, this.getHeight() / 15);
    int outW = game.level.tilemap.width * scale;
    int outH = game.level.tilemap.height * scale;

    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g;
    g2.setColor(Color.white);

    // dibujar el escenario y escalarlo al tamaño del panel
    g.drawImage(
        game.draw(),
        0, 0,
        outW, outH,
        null);
    g2.drawString("FPS: " + fps, 0, 10);
  }
}
