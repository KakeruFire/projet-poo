package Save;

import java.util.ArrayList;
import Sprite.Resource;
import ui.Inventory;

public class AvatarState {
    private int cellX, cellY, money;
    private Inventory inventory;

    public AvatarState(int money, Inventory inventory, int cellX, int cellY) {
        this.money = money;
        this.inventory = inventory;
        this.cellX = cellX;
        this.cellY = cellY;
    }
    
    // * Getters
    public Inventory getInventory() {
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
    public void setInventory(Inventory inventory) {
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
        this.inventory.addResource(resource);
    }

    public void removeResourceFromInventory(Resource resource) {
        this.inventory.removeResource(resource.getName(), 1);
    }
}
