package Sprite;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Map.CellPanel;
import Save.MarketState;
import Save.ResourceState;
import ui.Inventory;
import ui.MarketUi;

public class Market extends Sprite {
    private int money; // Somme d'argent du joueur
    private boolean isOpen; // Indique si le marché est ouvert
    private Inventory inventory; // Inventaire du joueur (nom de la ressource et quantité)
    private HashMap<String, Integer> prices; // Prix des ressources, basé sur la rareté ou la complexité

    private Avatar avatar;
    private MarketUi marketUi;

    private static String imagePath = "Buildings/Market.png";
    private static int width = CellPanel.CELL_SIZE * 2;
    private static int height = CellPanel.CELL_SIZE * 2;

    private static int widthScreen;
    private static int heightScreen;

    public static int getWidthScreen() {
        return widthScreen;
    }

    public static int getHeightScreen() {
        return heightScreen;
    }

    public Avatar getAvatar() {
        return avatar;
    }

    public MarketUi getMarketUi() {
        return marketUi;
    }

    public Market(int x, int y, int widthScreen, int heightScreen, Avatar avatar) {
        super(imagePath, x, y, width, height);
        this.avatar = avatar;
        this.isOpen = false;
        this.prices = new HashMap<>();
        this.inventory = avatar.getInventory();

        this.widthScreen = widthScreen;
        this.heightScreen = heightScreen;

        marketUi = new MarketUi(avatar, this, inventory.getResources());

        // Exemple de prix de ressources
        prices.put("Wood", 50);
        prices.put("Stone", 75);
        prices.put("Iron", 100);
        prices.put("Machine", 500); // Exemple de machine à acheter

    }

    /*
     * public void sellResource(String resourceName, int quantity, Avatar avatar) {
     * if (inventory.containsKey(resourceName) && inventory.get(resourceName) >=
     * quantity) {
     * int totalPrice = prices.get(resourceName) * quantity;
     * money += totalPrice; // Ajouter l'argent de la vente
     * inventory.put(resourceName, inventory.get(resourceName) - quantity); //
     * Réduire la quantité
     * avatar.addMoney(totalPrice); // Ajouter l'argent à l'avatar
     * }
     * }
     */

    public void buyResource(String resourceName, int quantity, Avatar avatar) {
        Resource marketResource = null;

        // Parcourir l'inventaire du marché pour trouver la ressource
        for (Resource res : inventory.getResources()) {
            if (res.getName().equals(resourceName)) {
                marketResource = res;
                break;
            }
        }

        if (marketResource == null || marketResource.getNumber() < quantity) {
            System.out.println("Ressource indisponible ou quantité insuffisante.");
            return;
        }

        // Calculer le coût total
        int totalCost = prices.getOrDefault(resourceName, 0) * quantity;

        if (avatar.getMoney() >= totalCost) {
            // Réduire la quantité dans l'inventaire du marché
            marketResource.reduceNumber(quantity);

            // Mise à jour de l'avatar
            avatar.removeMoney(totalCost);

            // Ajouter les ressources dans l'inventaire de l'avatar
            for (int i = 0; i < quantity; i++) {
                Resource resourceCopy = createResourceCopy(marketResource);
                avatar.getInventory().addResource(resourceCopy);
            }

            System.out.println("Vous avez acheté " + quantity + " " + resourceName + " pour " + totalCost + " pièces.");
        } else {
            System.out.println("Vous n'avez pas assez d'argent.");
        }
    }

    private Resource createResourceCopy(Resource resource) {
        return new Resource(
                resource.getName(),
                resource.getRarity(),
                resource.getHarvestTime(),
                resource.getX() / CellPanel.CELL_SIZE,
                resource.getY() / CellPanel.CELL_SIZE,
                resource.getImagePath(),
                resource.getPrice(),
                1 // Une unité à la fois
        ) {
            @Override
            public long getCooldownDuration() {
                return resource.getCooldownDuration();
            }
        };
    }

    @Override
    public void render(Graphics gc) {
        super.render(gc); // Dessiner l'image de base du marché
        if (isOpen) {
            marketUi.setVisible(true);
        }
    }

    public void toggleMarket() {
        isOpen = !isOpen; // Basculer l'état du marché (ouvert/fermé)
    }

    public boolean isMarketOpen() {
        return isOpen;
    }

    public void closeMarket() {
        isOpen = false;
        System.out.println("market set a " + isOpen);
    }

    public void openMarket() {
        isOpen = true;
    }

    public int getMoney() {
        return money;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public HashMap<String, Integer> getPrices() {
        return prices;
    }

    public void updateGridForMarket(List<List<CellPanel>> grid, int startCellX, int startCellY) {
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

    public Map<String, Integer> getAvailableResources() {
        Map<String, Integer> availableResources = new HashMap<>();
        for (Resource res : inventory.getResources()) {
            if (res.getNumber() > 0) {
                availableResources.put(res.getName(), res.getNumber());
            }
        }
        return availableResources;
    }

    // ! Méthodes pour la sauvegarde
    public MarketState toState() {
        // Convertir les ressources de l'inventaire en `ResourceState`
        ArrayList<ResourceState> resourceStates = new ArrayList<>();
        for (Resource resource : inventory.getResources()) {
            resourceStates.add(resource.toState());
        }

        // Retourner un MarketState
        return new MarketState(
                getX() / CellPanel.CELL_SIZE, // Convertir en coordonnées cellules
                getY() / CellPanel.CELL_SIZE, // Convertir en coordonnées cellules
                resourceStates,
                prices // Copier les prix directement
        );
    }

    public static Market fromState(MarketState state, Avatar avatar) {
        Market market = new Market(
                state.getX(),
                state.getY(),
                widthScreen,
                heightScreen,
                avatar);

        // Restaurer les ressources
        ArrayList<Resource> resources = new ArrayList<>();
        for (ResourceState resourceState : state.getResources()) {
            resources.add(Resource.fromState(resourceState));
        }
        market.getInventory().setResources(resources);

        // Restaurer les prix
        market.getPrices().putAll(state.getPrices());

        return market;
    }
}
