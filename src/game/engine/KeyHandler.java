package game.engine;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * KeyHandler
 *
 * Define teclas específicas como izquierda y derecha y proporciona metodos para
 * saber si están siendo presinadas en el update.
 *
 * Aquí se añadirán las teclas necesarias
 */
public class KeyHandler implements KeyListener {
  boolean[] fisico = new boolean[256];
  boolean[] antes = new boolean[256];
  boolean[] ahora = new boolean[256];

  @Override
  public void keyPressed(KeyEvent e) {
    set(e.getKeyCode(), true);
  }

  @Override
  public void keyReleased(KeyEvent e) {
    set(e.getKeyCode(), false);
  }

  @Override
  public void keyTyped(KeyEvent e) {
  }

  private void set(int code, boolean val) {
    if (code >= 0 && code < fisico.length) {
      fisico[code] = val;
    }
  }

  public synchronized void update() {
    System.arraycopy(ahora, 0, antes, 0, ahora.length);
    System.arraycopy(fisico, 0, ahora, 0, fisico.length);
  }

  private boolean mantenida(int code) {
    return ahora[code];
  }

  private boolean presionada(int code) {
    return ahora[code] && !antes[code];
  }

  public boolean quit() {
    System.out.println("QUIT");
    return presionada(KeyEvent.VK_Q);
  }

  public boolean izquierda() {
    return mantenida(KeyEvent.VK_A);
  }

  public boolean derecha() {
    return mantenida(KeyEvent.VK_D);
  }

  public boolean saltoMantenido() {
    return mantenida(KeyEvent.VK_SPACE);
  }

  public boolean saltoPresionado() {
    return presionada(KeyEvent.VK_SPACE);
  }
}
