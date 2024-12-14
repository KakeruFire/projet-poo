package Map ;
import java.awt.*;
// Classe CellPanel: Représente une cellule unique
class CellPanel {
    public static final int CELL_SIZE = 40;
    private int x;
    private int y;
    private boolean walkable;

    public CellPanel(int x, int y, boolean walkable) {
        this.x = x;
        this.y = y;
        this.walkable = walkable;
    }

    public boolean isWalkable() {
        return walkable;
    }

    public void render(Graphics g) {
        g.setColor(walkable ? Color.GREEN : Color.GRAY);
        g.fillRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
        g.setColor(Color.BLACK);
        g.drawRect(x * CELL_SIZE, y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
    }
}