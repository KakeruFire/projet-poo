package Sprite;

import java.awt.Graphics;
import java.util.ArrayList;

import Map.GameMap;
import ui.Inventory;

public abstract class Machine extends Sprite {
    private String type;
    private int capacity;
    private ArrayList<Resource> inv; 
    private boolean isInvVisible;
    private int price ;
    private boolean isBeingPlaced;
    private final Inventory inventory ;

    public Machine(String type, int capacity, String imagePath, int x, int y, int width, int height, int price,Inventory inventory) {
        super(imagePath, x, y, width, height);
        this.type = type;
        this.capacity = capacity;
        this.inv = new ArrayList<>();
        this.isInvVisible = false;
        this.price = price ;
        this.isBeingPlaced = false ;
        this.inventory = inventory ;
    }

    // Getters et Setters
    public String getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isFull() {
        return inv.size() >= capacity;
    }

    public boolean isEmpty() {
        return inv.isEmpty();
    }

    public ArrayList<Resource> getInv() {
        return inv;
    }

    public boolean isInvVisible() {
        return isInvVisible;
    }

    public void toggleInvVisibility() {
        isInvVisible = !isInvVisible;
    }

    public void setBeingPlaced(boolean isBeingPlaced) {
        this.isBeingPlaced = isBeingPlaced;
    }

    public boolean isBeingPlaced() {
        return isBeingPlaced;
    }

    public void addResource(Resource resource) {
        if (!isFull()) {
            inv.add(resource);
        }
    }

    public boolean removeResource(Resource resource) {
        return inv.remove(resource);
    }

    // Vérifie si la machine peut être placée sur une cellule donnée
    public boolean canBePlaced(int cellX, int cellY, GameMap map) {
        return map.isCellEmpty(cellX, cellY);
    }

    // Méthodes abstraites
    public abstract void operate();

    public abstract void update(GameMap map);

    public void render(Graphics gc) {
        super.render(gc);
    }

    public boolean transferToMainInventory(Resource resource) {
        if (inv.contains(resource)) {
            inv.remove(resource);
            inventory.addResource(resource);
            return true;
        }
        return false;
    }
}
