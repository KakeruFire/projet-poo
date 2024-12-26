package Sprite;

import java.awt.*;
import java.util.ArrayList;

import core.Direction;
import ui.Inventory;
import Map.CellPanel;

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

    public void move(Direction direction, Map.Map map) {
        int newCellX = getCellX();  // Coordonnée logique actuelle
        int newCellY = getCellY();
    
        switch (direction) {
            case UP -> newCellY--;
            case DOWN -> newCellY++;
            case LEFT -> newCellX--;
            case RIGHT -> newCellX++;
        }
    
        // Vérifier si la case cible est walkable
        if (map.canWalk(newCellX, newCellY)) {
            // Mise à jour des coordonnées logiques
            setCellX(newCellX);  // Utilise le setter pour mettre à jour la position en cellules
            setCellY(newCellY);
    
            // Mise à jour des coordonnées en pixels pour la position graphique
            targetX = newCellX * CellPanel.CELL_SIZE;
            targetY = newCellY * CellPanel.CELL_SIZE;
        }
    }
    
    // Mise à jour pour un déplacement progressif
    public void update() {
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
