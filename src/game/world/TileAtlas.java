package game.world;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class TileAtlas {
    public static final int TILE_SIZE = 16;

    public static final int EMPTY = 0;          // esto es 0,0 porque esa casilla esta vacia

    // Fila 0: sólidos
    public static final int FLOOR = 1;          
    public static final int WALL = 2;           

    // Fila 1: interacciones
    public static final int SCRATCH_LEFT = 8;   
    public static final int SCRATCH_RIGHT = 9;  
    public static final int SHELF_LEFT = 10;    
    public static final int SHELF_MID = 11;     
    public static final int SHELF_RIGHT = 12;   

    // Fila 2: fondo
    public static final int BG_WOOD = 16;       //esto es la madera que ira de fondo

    private final int cols;
    private final int rows;
    private final int[][] tiles;

    public TileAtlas(String resourcePath) {
        BufferedImage img = loadAsARGB(resourcePath); //sirve para traer la imagen
        this.cols = img.getWidth() / TILE_SIZE;
        this.rows = img.getHeight() / TILE_SIZE;
        this.tiles = new int[cols * rows][TILE_SIZE * TILE_SIZE];

        for (int ty = 0; ty < rows; ty++) {
            for (int tx = 0; tx < cols; tx++) {
                int id = ty * cols + tx;
                img.getRGB(
                    tx * TILE_SIZE,
                    ty * TILE_SIZE,
                    TILE_SIZE,
                    TILE_SIZE,
                    tiles[id],
                    0,
                    TILE_SIZE
                );
            }
        }
    }

    public int[] getTile(int id) {
        if (id < 0 || id >= tiles.length) {
            throw new IndexOutOfBoundsException(
                "Tile ID fuera de rango: " + id + " (max: " + (tiles.length - 1) + ")"
            );
        }
        return tiles[id];
    }

    public int getTileCount() {
        return tiles.length;
    }

    private BufferedImage loadAsARGB(String path) {
        try (InputStream in = TileAtlas.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException("No se encontró el atlas en el classpath: " + path);
            }
            BufferedImage raw = ImageIO.read(in);
            if (raw == null) {
                throw new IllegalStateException("El archivo no es una imagen válida: " + path);
            }

            BufferedImage argb = new BufferedImage(
                raw.getWidth(),
                raw.getHeight(),
                BufferedImage.TYPE_INT_ARGB
            );
            Graphics2D g = argb.createGraphics();
            g.drawImage(raw, 0, 0, null);
            g.dispose();
            return argb;
        } catch (IOException e) {
            throw new RuntimeException("Error leyendo el atlas: " + path, e);
        }
    }
}