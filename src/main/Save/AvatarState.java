package Save;

import java.util.ArrayList;
import Sprite.Resource;

public class AvatarState {
    private int cellX, cellY, money;
    private ArrayList<Resource> inventory;

    public AvatarState(int money, ArrayList<Resource> inventory, int cellX, int cellY) {
        this.money = money;
        this.inventory = inventory;
        this.cellX = cellX;
        this.cellY = cellY;
    }
    
    // * Getters
    public ArrayList<Resource> getInventory() {
        return inventory;
    }
    
    public int getMoney() {
        return money;
    }

    public int getCellX() {
        return cellX;
    }

    public int getCellY() {
        return cellY;
    }

    // * Setters
    public void setInventory(ArrayList<Resource> inventory) {
        this.inventory = inventory;
    }

    public void setMoney(int money) {
        this.money = money;
    }
    
    public void setCellX(int cellX) {
        this.cellX = cellX;
    }

    public void setCellY(int cellY) {
        this.cellY = cellY;
    }

    // * Méthodes pour l'inventaire
    public void addResourceToInventory(Resource resource) {
        this.inventory.add(resource);
    }

    public boolean removeResourceFromInventory(Resource resource) {
        return this.inventory.remove(resource);
    }
}
