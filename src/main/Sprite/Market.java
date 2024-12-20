package Sprite;

import java.awt.*;
import java.util.HashMap;
import java.util.List;

import Map.CellPanel;
import Map.Map;
import ui.MarketUi;

public class Market extends Sprite{
    private Sprite marketSprite;
    private int money; // Somme d'argent du joueur
    private boolean isOpen; // Indique si le marché est ouvert
    private HashMap<String, Integer> inventory; // Inventaire du joueur (nom de la ressource et quantité)
    private HashMap<String, Integer> prices; // Prix des ressources, basé sur la rareté ou la complexité

    private static String imagePath = "Buildings/Market.png" ;
    private static int width = CellPanel.CELL_SIZE * 2;
    private static int height = CellPanel.CELL_SIZE * 2;

    private MarketUi marketUi;  // Référence à la classe MarketUi

    public Market(int x, int y) {
        super(imagePath, x, y, width, height) ;
        // Initialisation de l'objet marché à partir des coordonnées
        
        this.marketSprite = new Sprite((1500 - width) / 2,(730 - height) / 2, 800, 800);
        this.money = 1000; // Exemple d'argent initial
        this.isOpen = false;
        this.inventory = new HashMap<>();
        this.prices = new HashMap<>();

        marketUi = new MarketUi(this);
        
        // Exemple de prix de ressources
        prices.put("Wood", 50);
        prices.put("Stone", 75);
        prices.put("Iron", 100);
        prices.put("Machine", 500); // Exemple de machine à acheter
    }

    // Méthode pour vendre une ressource
    public void sellResource(String resourceName, int quantity, Avatar avatar) {
        if (inventory.containsKey(resourceName) && inventory.get(resourceName) >= quantity) {
            int totalPrice = prices.get(resourceName) * quantity;
            money += totalPrice; // Ajouter l'argent de la vente
            inventory.put(resourceName, inventory.get(resourceName) - quantity); // Réduire la quantité dans l'inventaire
            avatar.addMoney(totalPrice); // Ajouter l'argent à l'avatar (si cette méthode existe)
        }
    }

    // Méthode pour acheter une ressource ou machine
    public void buyResource(String resourceName, int quantity, Avatar avatar) {
        int totalCost = prices.get(resourceName) * quantity;
        if (money >= totalCost) {
            money -= totalCost; // Retirer l'argent du marché
            inventory.put(resourceName, inventory.getOrDefault(resourceName, 0) + quantity); // Ajouter à l'inventaire du marché
            avatar.removeMoney(totalCost); 
        }
    }

    @Override
    // Méthode pour afficher le marché
    public void render(Graphics gc) {
        super.render(gc);
        if (isOpen) {
            marketUi.render(gc);
        }
    }

    public boolean isMarketOpen() {
        return isOpen;
    }

    public int getMoney() {
        return money;
    }

    // Méthode pour ouvrir le marché
    public void openMarket(Avatar avatar, Map map) {
        isOpen = true;
    }
    
    // Méthode pour fermer le marché
    public void closeMarket() {
        isOpen = false;
    }

    public HashMap<String, Integer> getInventory() {
        return inventory;
    }

    public HashMap<String, Integer> getPrices() {
        return prices;
    }

    public void updateGridForMarket(List<List<CellPanel>> grid,int startCellX, int startCellY) {
        int size = 2; // Taille du marché : 2x2 cellules
        for (int row = startCellY; row < startCellY + size; row++) {
            for (int col = startCellX; col < startCellX + size; col++) {
                if (row < grid.size() && col < grid.get(row).size()) {
                    CellPanel cell = grid.get(row).get(col);
                    cell.setMarket(true); // Marque la cellule comme appartenant au marché
                }
            }
        }
    }
}
