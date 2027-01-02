import game.Game;
import game.engine.GamePanel;
import game.engine.Window;

/**
 * Main
 */
public class Main {
  public static void main(String[] args) throws Exception {
    Window window = new Window();

    Game game = new Game();
    GamePanel panel = new GamePanel(game);

    window.add(panel);
    window.pack();
    window.setVisible(true);

    panel.requestFocusInWindow();
    panel.startGameThread();
  }
}
