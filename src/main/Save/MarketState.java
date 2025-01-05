package Save;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * La classe MarketState représente l'état du marché dans le jeu.
 * Elle contient sa position, les ressources disponibles, et leurs prix.
 * 
 * @version 1.0
 */
public class MarketState {
    private int x; // Position X du marché (en cellules)
    private int y; // Position Y du marché (en cellules)
    private ArrayList<ResourceState> resources; // Ressources disponibles dans le marché
    private HashMap<String, Integer> prices; // Prix des ressources dans le marché

    /**
     * Constructeur de la classe MarketState.
     * 
     * @param x la position X du marché.
     * @param y la position Y du marché.
     * @param resources la liste des ressources disponibles au marché.
     * @param prices une carte contenant les prix des ressources.
     */
    public MarketState(int x, int y, ArrayList<ResourceState> resources, HashMap<String, Integer> prices) {
        this.x = x;
        this.y = y;
        this.resources = resources;
        this.prices = prices;
    }

    // Getters et Setters
    /**
     * Retourne la position X du marché.
     * 
     * @return la position X.
     */
    public int getX() {
        return x;
    }

    /**
     * Définit la position X du marché.
     * 
     * @param x la nouvelle position X.
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Retourne la position Y du marché.
     * 
     * @return la position Y.
     */
    public int getY() {
        return y;
    }

    /**
     * Définit la position Y du marché.
     * 
     * @param y la nouvelle position Y.
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Retourne les ressources disponibles du marché.
     * 
     * @return la liste des ressources.
     */
    public ArrayList<ResourceState> getResources() {
        return resources;
    }

    /**
     * Définit les ressources diponibles dans le marché.
     * 
     * @param resources la nouvelle liste de ressources.
     */
    public void setResources(ArrayList<ResourceState> resources) {
        this.resources = resources;
    }

    /**
     * Retourne les prix des ressources du marché.
     * 
     * @return les prix prices.
     */
    public HashMap<String, Integer> getPrices() {
        return prices;
    }

    /**
     * Définit les prix des ressources dans le marché.
     * 
     * @param prices les nouveaux prix prices.
     */
    public void setPrices(HashMap<String, Integer> prices) {
        this.prices = prices;
    }
}