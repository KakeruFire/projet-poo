package Map ;

// Classe Map: Gestionnaire de la carte
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import Sprite.* ;
import Sprite.ResourceType.Wood;
import core.GameWindow;
import Sprite.ResourceType.Fruit;

public class Map {
    private List<List<CellPanel>> grid;
    private ArrayList<Resource> resources; // Liste des ressources sur la carte
    private Market market;
    private int rows;
    private int cols;
    private boolean walkable ;
    private Avatar avatar ;

    private GameWindow gameWindow ; 

    public Map(int rows, int cols, GameWindow gameWindow, Avatar avatar) {
        this.avatar = avatar ;
        this.rows = rows;
        this.cols = cols;
        this.grid = new ArrayList<>();
        this.resources = new ArrayList<>();
        this.gameWindow = gameWindow ;

        for (int i = 0; i < rows; i++) {
            List<CellPanel> row = new ArrayList<>();
            for (int j = 0; j < cols; j++) {
                boolean walkable = Math.random() > 0.2; // Exemple: 80% des cases sont accessibles
                row.add(new CellPanel(j, i, walkable));
            }
            grid.add(row);
        }

        market = new Market (15, 15,gameWindow.getWidthScreen(), gameWindow.getHeightScreen(), avatar) ;
        market.setPositionInCells(15, 7);
        market.updateGridForMarket(grid,15, 15) ;

        System.out.println("Market Cell X: " + market.getCellX());
        System.out.println("Market Cell Y: " + market.getCellY());
        System.out.println("Market Pixel X: " + market.getX());
        System.out.println("Market Pixel Y: " + market.getY());

         // Ajout des ressources sur la carte
         spawnResources();
    }

    public Market getMarket() {
        return market; // Retourne l'instance du marché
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
            resources.add(ressource); // Ajouter la ressource à la liste
        }
    }
    

    public boolean canWalk(int x, int y) {
        if (x < 0 || x >= cols || y < 0 || y >= rows) return false;
        return grid.get(y).get(x).isWalkable();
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

        // Dessiner le marché
        if (market != null) {
            market.render(gc);
        }

        // Dessiner le héros
        hero.render(gc);
    }

    public Resource getResourceAt(int x, int y) {
        for (Resource resource : resources) {
            if (resource.getX() == x && resource.getY() == y) {
                return resource; // Retourne la ressource trouvée
            }
        }
        return null; // Aucun résultat
    }
    

    // Getter pour les ressources (utile pour la gestion des récoltes)
    public ArrayList<Resource> getRessources() {
        return resources;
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
}
