import javax.swing.JFrame;

import game.engine.GamePanel;

/**
 * Main.
 *
 * Inicializa la ventana del juego con sus propiedades y nombre.
 * Aquí se definirá también el icono.
 */
public class Main {
  public static void main(String[] args) throws Exception {
    JFrame window = new JFrame();
    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    window.setResizable(false);
    window.setTitle("Game title");

    GamePanel gamePanel = new GamePanel();
    window.add(gamePanel);

    window.setLocationRelativeTo(null);

    window.pack();
    window.setVisible(true);

    gamePanel.startGameThread();
  }
}
