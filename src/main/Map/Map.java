package Map ;

// Classe Map: Gestionnaire de la carte
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import Sprite.* ;

public class Map { 
    private List<List<CellPanel>> grid;
    private ArrayList<Machine> machines;
    private int rows;
    private int cols;

    public Map(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new ArrayList<>();
        this.machines = new ArrayList<>(); // Liste des machines sur la carte

        for (int i = 0; i < rows; i++) {
            List<CellPanel> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                boolean walkable = Math.random() > 0.2; // Exemple: 80% des cases sont accessibles
                row.add(new CellPanel(j, i, walkable));
            }
            grid.add(row);
        }
    }

    public void spawnCollector(Resource resourceType, int capacity) {
        int x, y;
        do {
            x = (int) (Math.random() * cols); // Générer un indice X
            y = (int) (Math.random() * rows); // Générer un indice Y
        } while (!canWalk(x, y) || cellHasMachine(x, y)); // Vérifie que la case est walkable et sans machine
    
        // Créer un collecteur
        Collector collector = new Collector(resourceType, capacity, x, y);
    
        // Ajouter le collecteur à la liste des machines
        machines.add(collector);
    
        System.out.println("Collecteur placé sur la case (" + x + ", " + y + ")");
    }

    private boolean cellHasMachine(int x, int y) {
        for (Machine machine : machines) {
            if (machine.getX() == x && machine.getY() == y) {
                return true;
            }
        }
        return false;
    }  
    
    public void render(Graphics gc, Avatar hero) {
        for (List<CellPanel> row : grid) {
            for (CellPanel cell : row) {
                cell.render(gc);
            }
        }
    
        // Dessiner les machines (collecteurs)
        for (Machine machine : machines) {
            machine.render(gc);
        }
    
        // Dessiner le héros
        hero.render(gc);
    }

    public boolean canWalk(int x, int y) {
        if (x < 0 || x >= cols || y < 0 || y >= rows) return false;
        return grid.get(y).get(x).isWalkable();
    }

    public Machine getMachineAt(int mouseX, int mouseY) {
        for (Machine machine : machines) {
            if (machine.isClicked(mouseX, mouseY)) {
                return machine;
            }
        }
        return null;
    }
    

}
