import game.engine.GamePanel;
import game.engine.Window;

/**
 * Main
 *
 * Inicializa la ventana del juego con sus propiedades y nombre
 * Aquí se definirá también el icono
 */
public class Main {
  public static void main(String[] args) throws Exception {
    Window window = new Window();
    GamePanel gamePanel = new GamePanel();
    window.add(gamePanel);
    window.pack();
    gamePanel.startGameThread();
  }
}
