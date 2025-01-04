package Map ;

// Classe Map: Gestionnaire de la carte
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import Sprite.* ;
import Sprite.ResourceType.Wood;
import core.Direction;
import core.GameWindow;
import ui.Inventory;
import Sprite.ResourceType.Chicken;
import Sprite.ResourceType.Fruit;

public class GameMap { 
    private List<List<CellPanel>> grid;
    private ArrayList<Machine> machines;
    private ArrayList<Resource> resources; // Liste des ressources sur la carte
    private Market market;
    private int rows;
    private int cols;
    private Avatar avatar ; 

    public GameMap(int rows, int cols, GameWindow gameWindow, Avatar avatar) {
        this.avatar = avatar ;
        this.rows = rows;
        this.cols = cols;
        this.grid = new ArrayList<>();
        this.machines = new ArrayList<>(); // Liste des machines sur la carte
        this.resources = new ArrayList<>(); // Liste de resources sur la carte

        for (int i = 0; i < rows; i++) {
            List<CellPanel> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                boolean walkable = Math.random() > 0.2; // Exemple: 80% des cases sont accessibles
                row.add(new CellPanel(j, i, walkable));
            }
            grid.add(row);
        }

        market = new Market (15, 15,gameWindow.getWidthScreen(), gameWindow.getHeightScreen(), this.avatar) ;
        market.setPositionInCells(15, 7);
        market.updateGridForMarket(grid,15, 15) ;

        System.out.println("Market Cell X: " + market.getCellX());
        System.out.println("Market Cell Y: " + market.getCellY());
        System.out.println("Market Pixel X: " + market.getX());
        System.out.println("Market Pixel Y: " + market.getY());
        // Ajout des ressources sur la carte
        spawnResources();
    }

    public ArrayList<Machine> getMachines() {
        return machines;
    }

    public ArrayList<Resource> getResources() {
        return resources;
    }

    public Market getMarket() {
        return market; // Retourne l'instance du marché
    }

    public int getCols () {
        return cols; 
    }
    
    public int getRows() {
        return rows;
    }
    
    // Méthode pour générer des ressources sur la carte
    private void spawnResources() {
        for (int i = 0; i < 5; i++) { // Crée 5 ressources pour l'exemple
            int x, y;
            // Placement aléatoire de ressources sur des cases walkables
            do {
                x = (int)(Math.random() * cols); // Générer un nombre aléatoire pour X
                y = (int)(Math.random() * rows); // Générer un nombre aléatoire pour Y
            } while (!grid.get(y).get(x).isWalkable() || isCellInMarket(x, y)); // Assure que la case est walkable
    
            // Créer une ressource aléatoire (Wood ou Fruit)
            Resource ressource = (i % 2 == 0) ? new Wood(x, y) : new Fruit(x, y);
            Resource test = new Wood(5, 5);
            resources.add(test);
            resources.add(ressource); // Ajouter la ressource à la liste
        }
        Resource pouletemp = new Chicken () ;
        pouletemp.setCellX(6) ;
        pouletemp.setCellY(7) ;
        resources.add(pouletemp) ;

        Machine collector = new Collector (pouletemp, 10, 0, 0) ;
        machines.add(collector) ;
        boolean placed = false;

    // Vérifie les cases adjacentes pour trouver un emplacement vide
    for (Direction direction : Direction.values()) {
        int adjacentX = pouletemp.getCellX() + direction.getDeltaX();
        int adjacentY = pouletemp.getCellY() + direction.getDeltaY();

        if (isValidCell(adjacentX, adjacentY) && isCellEmpty(adjacentX, adjacentY)) {
            collector.setPositionInCells(adjacentX, adjacentY);
            machines.add(collector);
            placed = true;
            break;
        }
    }

    if (!placed) {
        System.out.println("Aucune case adjacente libre pour placer la machine.");
    }
    }


    public boolean placeMachineAtAvatar(Machine machine) {
        int avatarX = avatar.getCellX();
        int avatarY = avatar.getCellY();
    
        if (isCellEmpty(avatarX, avatarY)) {
            machine.setPositionInCells(avatarX, avatarY);
            machines.add(machine);
            return true;
        } else {
            System.out.println("La case est déjà occupée. Impossible de placer la machine.");
            return false;
        }
    }
    

    private boolean cellHasMachine(int cellX, int cellY) {
        for (Machine machine : machines) {
            if (machine.getCellX() == cellX && machine.getCellY() == cellY) {
                return true;
            }
        }
        return false;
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

    public boolean placeMachineFromInventory(Machine machine, Inventory inventory) {
    int avatarX = avatar.getCellX();
    int avatarY = avatar.getCellY();

    // Vérifie si l'avatar est adjacent à une ressource
    if (isAdjacentToResource(avatarX, avatarY)) {
        // Vérifie si la cellule de l'avatar est vide
        if (isCellEmpty(avatarX, avatarY)) {
            // Place la machine sur la cellule de l'avatar
            machine.setPositionInCells(avatarX, avatarY);
            machines.add(machine);

            // Retire la machine de l'inventaire
            inventory.removeMachine(machine);

            System.out.println("Machine placée avec succès à (" + avatarX + ", " + avatarY + ").");
            return true;
        } else {
            System.out.println("La cellule est déjà occupée.");
        }
    } else {
        System.out.println("Aucune ressource adjacente pour placer la machine.");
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
            if (resource.getX() == x && resource.getY() == y) {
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
    

    // Getter pour les ressources (utile pour la gestion des récoltes)
    public ArrayList<Resource> getRessources() {
        return resources;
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

        if (isValidCell(neighborX, neighborY) && getCell(neighborX, neighborY).containsResource()) {
            return true;
        }
    }
    return false;
    }

    public boolean addMachine(int x, int y, Machine machine) {
        if (isCellEmpty(x, y)) {
            getCell(x, y).setMachine(machine); // Associe la machine à la cellule
            return true;
        }
        return false;
    }
    
    
}
