package game.engine;

import javax.swing.JFrame;

/**
 * Window
 * Inicializa la ventana del juego con sus propiedades y nombre
 * Aquí se definirá también el icono
 */
public class Window extends JFrame {
  // Inicializa la ventana con sus propiedades
  public Window() {
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setResizable(false);
    this.setTitle("Game title");
    this.setLocationRelativeTo(null);
  }
}
