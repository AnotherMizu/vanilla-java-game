import game.engine.GamePanel;
import game.engine.Map;
import game.engine.Window;

/**
 * Main
 */
public class Main {
  public static void main(String[] args) throws Exception {
    Window window = new Window();
    Map map = new Map("ass/maps/map_01.tmx");
    GamePanel gamePanel = new GamePanel(map);

    window.add(gamePanel);
    window.pack();
    window.setVisible(true);
    gamePanel.requestFocusInWindow();
    gamePanel.startGameThread();
  }
}
