package Save;

import java.util.ArrayList;
import java.util.HashMap;

public class MarketState {
    private int x; // Position X du marché (en cellules)
    private int y; // Position Y du marché (en cellules)
    private ArrayList<ResourceState> resources; // Ressources disponibles dans le marché
    private HashMap<String, Integer> prices; // Prix des ressources dans le marché

    // Constructeur
    public MarketState(int x, int y, ArrayList<ResourceState> resources, HashMap<String, Integer> prices) {
        this.x = x;
        this.y = y;
        this.resources = resources;
        this.prices = prices;
    }

    // Getters et Setters
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public ArrayList<ResourceState> getResources() {
        return resources;
    }

    public void setResources(ArrayList<ResourceState> resources) {
        this.resources = resources;
    }

    public HashMap<String, Integer> getPrices() {
        return prices;
    }

    public void setPrices(HashMap<String, Integer> prices) {
        this.prices = prices;
    }
}