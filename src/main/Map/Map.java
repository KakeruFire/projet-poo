package Map ;

// Classe Map: Gestionnaire de la carte
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import Sprite.* ;

public class Map {
    private List<List<CellPanel>> grid;
    private int rows;
    private int cols;

    public Map(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            List<CellPanel> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                boolean walkable = Math.random() > 0.2; // Exemple: 80% des cases sont accessibles
                row.add(new CellPanel(j, i, walkable));
            }
            grid.add(row);
        }
    }

    public boolean canWalk(int x, int y) {
        if (x < 0 || x >= cols || y < 0 || y >= rows) return false;
        return grid.get(y).get(x).isWalkable();
    }

    public void render(Graphics g, Hero hero) {
        for (List<CellPanel> row : grid) {
            for (CellPanel cell : row) {
                cell.render(g);
            }
        }

        // Dessiner le héros
        g.setColor(Color.RED);
        g.fillOval(hero.getPosX() * CellPanel.CELL_SIZE, hero.getPosY() * CellPanel.CELL_SIZE, CellPanel.CELL_SIZE, CellPanel.CELL_SIZE);
    }
}
