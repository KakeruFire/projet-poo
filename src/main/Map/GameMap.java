package Map ;

// Classe Map: Gestionnaire de la carte
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;

import Sprite.* ;
import core.Direction;
import core.GameWindow;
import ui.MachineSettingsUi;
import Sprite.ResourceType.Avoine;
import Sprite.ResourceType.Ble;
import Sprite.ResourceType.Eggs;

public class GameMap { 
    private List<List<CellPanel>> grid;
    private ArrayList<Machine> machines; //Liste des machines sur la carte
    private ArrayList<Resource> resources; //Liste des ressources sur la carte
    private Market market;
    private int rows;
    private int cols;
    private Avatar avatar ; 

    public GameMap(int rows, int cols, GameWindow gameWindow, Avatar avatar) {
        this.avatar = avatar ;
        this.rows = rows;
        this.cols = cols;
        this.grid = new ArrayList<>();
        this.machines = new ArrayList<>();
        this.resources = new ArrayList<>(); 

        for (int i = 0; i < rows; i++) {
            List<CellPanel> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                boolean walkable = Math.random() > 0.2; 
                row.add(new CellPanel(j, i, walkable));
            }
            grid.add(row);
        }

        market = new Market (15, 15,gameWindow.getWidthScreen(), gameWindow.getHeightScreen(), this.avatar) ;
        market.setPositionInCells(15, 7);
        market.updateGridForMarket(grid,15, 15) ;
        // Ajout des ressources sur la carte
        spawnResources();
    }

    public ArrayList<Machine> getMachines() {
        return machines;
    }

    public ArrayList<Resource> getRessources() {
        return resources;
    }

    public Market getMarket() {
        return market; 
    }

    public int getCols () {
        return cols; 
    }
    
    public int getRows() {
        return rows;
    }
    
    // Méthode pour générer des ressources sur la carte
    private void spawnResources() {
        for (int i = 0; i < 5; i++) { // Crée 5 ressources
            int x, y;
            // Placement aléatoire de ressources sur des cases walkables
            do {
                x = (int)(Math.random() * cols); // Génére un nombre aléatoire pour X
                y = (int)(Math.random() * rows); // Génére un nombre aléatoire pour Y
            } while (!grid.get(y).get(x).isWalkable() || isCellInMarket(x, y));
    
            
            Resource ressource = (i % 2 == 0) ? new Ble(x,y) : new Avoine(x,y);// Créer une ressource aléatoire (Ble ou Avoine)
            resources.add(ressource); // Ajouter la ressource à la liste
        }
    }


    public boolean isCellEmpty(int x, int y){
        for (Machine machine : machines) {
            if(machine.getX() == x && machine.getY() == y){
                return false;
            }
        }
        for (Resource resource : resources) {
            if (resource.getX() == x && resource.getY() == y) {
                return false;
            }
        }
        return true;
    }

    public boolean placeMachineAtAvatar(Machine machine) {
    int avatarX = avatar.getCellX();
    int avatarY = avatar.getCellY();

    if (isAdjacentToResource(avatarX, avatarY)) {
        if (isCellEmpty(avatarX, avatarY)) {
            machine.setPositionInCells(avatarX, avatarY);
            machines.add(machine);

            if (machine instanceof Collector) {
                Collector collector = (Collector) machine;
                ArrayList<Resource> adjacentResources = getAdjacentResources(avatarX, avatarY);

                if (!adjacentResources.isEmpty()) {
                    // Afficher le panneau de réglage dans une fenêtre modale
                    JFrame settingsFrame = new JFrame("Réglages de la machine");
                    settingsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    settingsFrame.setSize(400, 300);

                    MachineSettingsUi settingsPanel = new MachineSettingsUi(collector, adjacentResources);
                    settingsFrame.add(settingsPanel);

                    // Centrer la fenêtre
                    settingsFrame.setLocationRelativeTo(null);
                    settingsFrame.setVisible(true);
                }
            }
            return true;
        }
    }
    return false;
}



    public void addResource(Resource resource){
        resources.add(resource);
    }
    
    public void render(Graphics gc, Avatar hero) {
        for (List<CellPanel> row : grid) {
            for (CellPanel cell : row) {
                cell.render(gc);
            }
        }
        for (Resource ressource : resources) {
            ressource.render(gc);
        }
        if (market != null) {
            market.render(gc);
        }
        // Rendu des machines
        for (Machine machine : machines) {
            machine.render(gc);
        }
        hero.render(gc);
    }

    public boolean canWalk(int x, int y) {
        if (x < 0 || x >= cols || y < 0 || y >= rows) return false;
        return grid.get(y).get(x).isWalkable();
    }

    public Machine getMachineAt(int cellX, int cellY) {
        for (Machine machine : machines) {
            if (machine.getCellX() == cellX && machine.getCellY() == cellY) {
                return machine;
            }
        }
        return null;
    }

    public Resource getResourceAt(int x, int y) {
        for (Resource resource : resources) {
            if (resource.getCellX() == x && resource.getCellY() == y) {
                return resource; // Retourne la ressource trouvée
            }
        }
        return null; // Aucun résultat
    }
    
    // Méthode pour récupérer une cellule à partir de ses coordonnées
    public CellPanel getCell(int x, int y) {
        if (isValidCell(x, y)) {
            return grid.get(y).get(x); // Accès via la grille
        }
        return null; // Retourne null si hors des limites
    }

    public void update(){
        for (Machine machine : machines) {
            if (machine instanceof Collector) {
                ((Collector) machine).update(this);
            } else if (machine instanceof Factory) {
                ((Factory) machine).update(this);
            }
        }
        for (Resource resource : resources) {
            resource.update();
        }
    }
    public boolean isMarketAdjacent(int avatarX, int avatarY, int marketX, int marketY) {
        // Vérifie si le joueur est adjacent à l'une des 4 cellules du marché
        return (Math.abs(avatarX - marketX) <= 1 && Math.abs(avatarY - marketY) <= 1) ||
               (Math.abs(avatarX - (marketX + 1)) <= 1 && Math.abs(avatarY - marketY) <= 1) ||
               (Math.abs(avatarX - marketX) <= 1 && Math.abs(avatarY - (marketY + 1)) <= 1) ||
               (Math.abs(avatarX - (marketX + 1)) <= 1 && Math.abs(avatarY - (marketY + 1)) <= 1);
    }

    // Vérifie si une cellule se trouve dans le marché
    private boolean isCellInMarket(int x, int y) {
        int marketX = market.getCellX();
        int marketY = market.getCellY();
        return (x >= marketX && x < marketX + 2) && (y >= marketY && y < marketY + 2);
    }

    public boolean isValidCell(int x, int y) {
        return x >= 0 && x < cols && y >= 0 && y < rows;
    }

    public boolean isAdjacentToResource(int cellX, int cellY) {
        for (Direction direction : Direction.values()) {
            int neighborX = cellX + direction.getDeltaX();
            int neighborY = cellY + direction.getDeltaY();
    
            for (Resource resource : resources) {
                if (resource.getCellX() == neighborX && resource.getCellY() == neighborY) {
                    System.out.println("Resource found directly at (" + neighborX + ", " + neighborY + ")");
                    return true;
                }
            }
        }
        return false;
    }
    
    public ArrayList<Resource> getAdjacentResources(int cellX, int cellY) {
        ArrayList<Resource> adjacentResources = new ArrayList<>();
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue; // Ignorer la cellule centrale
                Resource resource = getResourceAt(cellX + dx, cellY + dy);
                if (resource != null) {
                    adjacentResources.add(resource);
                }
            }
        }
        return adjacentResources;
    }
    
}
