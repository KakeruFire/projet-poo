package Sprite;

import java.awt.*;
import java.util.ArrayList;

import core.Direction;
import core.KeyHandler;
import ui.Inventory;
import Map.CellPanel;
import Map.Map;

public class Avatar extends Sprite{
    private int pixelX, pixelY; // Position en pixels pour animation fluide
    private int targetX, targetY; // Position cible en pixels
    private static final int SPEED = 5; // Vitesse de déplacement en pixels par frame

    private int money;

    private Inventory inventory; // Inventaire de l'avatar
    private boolean isHarvesting; // Indique si l'avatar est en train de récolter



    public Avatar(String imagePath, int x, int y, int width, int height) {
        super(imagePath, x, y, width, height);
        this.money = 100 ;
        
        this.inventory = new Inventory();
        this.isHarvesting = false;
    }


    public int getMoney() {
        return money;
    }

    public void addMoney(int amount) {
        if (amount > 0) {
            money += amount;
        } else {
            System.out.println("Montant invalide.");
        }
    }

    public boolean isAdjacentTo(int targetX, int targetY){
        int dx = Math.abs(getX() - targetX);
        int dy = Math.abs(getY() - targetY);
        return dx <= 1 && dy <= 1;
    }


    // Méthode pour retirer de l'argent
    public boolean removeMoney(int amount) {
        if (amount <= money) {
            this.money -= amount;
            return true; // Retrait réussi
        }
        return false; // Pas assez d'argent
    }

    public void move(Direction direction, Map map, KeyHandler keyHandler) {
        // Si la touche est relâchée, on arrête le mouvement
        if (!keyHandler.isDirectionPressed(direction)) {
            return; // Si la touche n'est plus enfoncée, l'avatar arrête de se déplacer
        }
    
        int newCellX = getCellX();  // Coordonnée logique actuelle
        int newCellY = getCellY();
    
        // Calculer les nouvelles coordonnées logiques en fonction de la direction
        switch (direction) {
            case UP -> newCellY--;
            case DOWN -> newCellY++;
            case LEFT -> newCellX--;
            case RIGHT -> newCellX++;
        }
    
        // Vérifier si la case cible est walkable
        if (map.canWalk(newCellX, newCellY)) {
            // Mise à jour des coordonnées logiques et de la cible en pixels
            setCellX(newCellX);
            setCellY(newCellY);
            targetX = newCellX * CellPanel.CELL_SIZE;
            targetY = newCellY * CellPanel.CELL_SIZE;
        }
    }
    
    public void update(KeyHandler keyHandler, Map map) {
        // Si l'avatar n'est pas en déplacement, vérifier les touches
        if (pixelX == targetX && pixelY == targetY) {
            if (keyHandler.upPressed) {
                move(Direction.UP, map, keyHandler);
            } else if (keyHandler.downPressed) {
                move(Direction.DOWN, map, keyHandler);
            } else if (keyHandler.leftPressed) {
                move(Direction.LEFT, map, keyHandler);
            } else if (keyHandler.rightPressed) {
                move(Direction.RIGHT, map, keyHandler);
            }
            return; // Rien à faire si l'avatar est déjà à la cible
        }
    
        // Mise à jour de la position pixelisée pour un déplacement fluide
        if (pixelX < targetX) pixelX = Math.min(pixelX + SPEED, targetX);
        if (pixelX > targetX) pixelX = Math.max(pixelX - SPEED, targetX);
        if (pixelY < targetY) pixelY = Math.min(pixelY + SPEED, targetY);
        if (pixelY > targetY) pixelY = Math.max(pixelY - SPEED, targetY);
    }
    
    

    public void interactWithResource(Resource resource, ArrayList<Resource> resources) {
        if (resource.getCellX() == this.getCellX() && resource.getCellY() == this.getCellY()) {
            // Marquer la ressource comme collectée
            resource.collect();
            // Ajouter la ressource à l'inventaire
            inventory.addResource(resource);
            // Retirer la ressource de la liste
            resources.remove(resource);
        }
    }  
    

    @Override
    public void render(Graphics gc) {
        if (getImage() != null) {
            // Affiche l'image de l'avatar à la position pixelisée
            gc.drawImage(getImage(), pixelX, pixelY, CellPanel.CELL_SIZE, CellPanel.CELL_SIZE, null);
        } else {
            // Si aucune image n'est définie, dessiner un cercle rouge
            System.out.println("Pas d'image trouvée pour l'avatar.");
            gc.setColor(Color.RED);
            gc.fillOval(pixelX, pixelY, CellPanel.CELL_SIZE, CellPanel.CELL_SIZE);
        }
    }

    // Méthode pour récupérer l'inventaire de l'avatar
    public Inventory getInventory() {
        return inventory;
    }
    

}
