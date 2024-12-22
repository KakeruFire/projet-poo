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

    private int health;

    private Inventory inventory; // Inventaire de l'avatar
    private boolean isHarvesting; // Indique si l'avatar est en train de récolter



    public Avatar(String imagePath, int x, int y, int width, int height) {
        super(imagePath, x, y, width, height);
        this.health = 100 ;
        
        this.inventory = new Inventory();
        this.isHarvesting = false;
    }


    public int getHealth() {
        return health;
    }

    public void decreaseHealth(int amount) {
        health = Math.max(0, health - amount);
    }

    public boolean isAdjacentTo(int targetX, int targetY){
        int dx = Math.abs(getX() - targetX);
        int dy = Math.abs(getY() - targetY);
        return dx <= 1 && dy <= 1;
    }

    // Méthode pour déplacer l'avatar
    public void move(Direction direction, Map.Map map) {
        int newX = getX();
        int newY = getY();

        switch (direction) {
            case UP -> newY--;
            case DOWN -> newY++;
            case LEFT -> newX--;
            case RIGHT -> newX++;
        }

        // Vérifier si la case cible est walkable
        if (map.canWalk(newX, newY)) {
            setX(newX);
            setY(newY);
            targetX = getX() * CellPanel.CELL_SIZE;
            targetY = getY() * CellPanel.CELL_SIZE;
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
        if (resource.getX() == this.getX() && resource.getY() == this.getY()) {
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
