import javax.swing.JFrame;

import game.engine.Game;

/**
 * Main.
 *
 * Inicializa la ventana del juego con sus propiedades y nombre.
 * Aquí se definirá también el icono.
 */
public class Main {

  public static void main(String[] args) throws Exception {
    Game game = new Game();
    JFrame f = new JFrame("Game");
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.setResizable(false);
    f.add(game);
    f.pack();
    f.setVisible(true);
    game.requestFocus();
    game.run();
  }
}
