package game.engine;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class Level {
    public Tileset tileset;
    public TileMap tilemap;

    public BufferedImage rasterLevel;

    public final String[] levelPaths = new String[] {
            "/tilemaps/01.tmx",
            "/tilemaps/02.tmx",
    };

    public Level(Tileset tileset, int levelId) {
        this.tileset = tileset;
        this.tilemap = new TileMap(levelPaths[levelId], this.tileset);
        rasterLevel = tilemap.rasterMap();
    }

    public void draw(Graphics g) {
        g.drawImage(rasterLevel, 0, 0, null);
    }
}
