import game.Game;
import game.engine.GamePanel;
import game.engine.Window;

/**
 * Main
 */
public class Main {
  public static void main(String[] args) throws Exception {
    System.setProperty("sun.java2d.uiScale", "1");

    Game game = new Game();
    GamePanel panel = new GamePanel(game);

    Window window = new Window();
    window.add(panel);
    window.pack();
    window.setVisible(true);

    panel.requestFocusInWindow();
    panel.startGameThread();
  }
}
