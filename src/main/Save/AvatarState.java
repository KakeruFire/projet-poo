package Save;

import Sprite.Resource;
import ui.Inventory;

/**
 * La classe AvatarState représente l'état de l'avatar dans une partie de jeu.
 * Elle stocke sa position, son argent, et son inventaire.
 * 
 * @version 1.0
 */
public class AvatarState {
    private int cellX, cellY, money;
    private Inventory inventory;

    /**
     * Constructeur de la classe AvatarState.
     * 
     * @param money l'argent possédé par l'avatar.
     * @param inventory l'inventaire de l'avatar.
     * @param cellX la position X de l'avatar en cellules.
     * @param cellY la position Y de l'avatar en cellules.
     */
    public AvatarState(int money, Inventory inventory, int cellX, int cellY) {
        this.money = money;
        this.inventory = inventory;
        this.cellX = cellX;
        this.cellY = cellY;
    }
    
    // * Getters
    /**
     * Retourne l'inventaire de l'avatar.
     * 
     * @return l'inventaire sous forme d'objet Inventory.
     */
    public Inventory getInventory() {
        return inventory;
    }
    
    /**
     * Retourne l'argent possédé par l'avatar.
     * 
     * @return la quantité d'argent.
     */
    public int getMoney() {
        return money;
    }

    /**
     * Retourne la position X de l'avatar en cellules.
     * 
     * @return la position X.
     */
    public int getCellX() {
        return cellX;
    }

    /**
     * Retourne la position Y de l'avatar en cellules.
     * 
     * @return la position Y.
     */
    public int getCellY() {
        return cellY;
    }

    // * Setters
    /**
     * Définit l'inventaire de l'avatar.
     * 
     * @param inventory le nouvel inventaire.
     */
    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    /**
     * Définit la quantité d'argent de l'avatar.
     * 
     * @param money la nouvelle quantité d'argent.
     */
    public void setMoney(int money) {
        this.money = money;
    }
    
    /**
     * Définit la position X de l'avatar en cellules.
     * 
     * @param cellX la nouvelle position X.
     */
    public void setCellX(int cellX) {
        this.cellX = cellX;
    }

    /**
     * Définit la position Y de l'avatar en cellules.
     * 
     * @param cellY la nouvelle position Y.
     */
    public void setCellY(int cellY) {
        this.cellY = cellY;
    }

    // * Méthodes pour l'inventaire
    /**
     * Ajoute une ressource à l'inventaire de l'avatar.
     * 
     * @param resource la ressource à ajouter.
     */
    public void addResourceToInventory(Resource resource) {
        this.inventory.addResource(resource);
    }

    /**
     * Retire une ressource de l'inventaire de l'avatar.
     * 
     * @param resource la ressource à retirer.
     */
    public void removeResourceFromInventory(Resource resource) {
        this.inventory.removeResource(resource.getName(), 1);
    }
}
