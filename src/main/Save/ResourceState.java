package Save;

/**
 * La classe ResourceState représente l'état d'une ressource dans le jeu.
 * Elle contient des informations telles que son nom, sa rareté, son prix, 
 * et sa position sur la carte.
 * 
 * @version 1.0
 */
public class ResourceState {
    private String name; // Nom de la ressource (ex: "Wood", "Stone")
    private int rarity;  // Rareté de la ressource
    private int harvestTime; // Temps de récolte en ms
    private boolean isAvailable; // Disponibilité de la ressource
    private int number; // Nombre limite de ressource à un endroit
    private int price; // Prix de la ressource
    private int x; // Position X en cellules
    private int y; // Position Y en cellules

    /**
     * Constructeur de la classe ResourceState.
     * 
     * @param name le nom de la ressource.
     * @param rarity la rareté de la ressource.
     * @param harvestTime le temps de récolte en millisecondes.
     * @param isAvailable si la ressource est disponible.
     * @param number le nombre d'unités disponibles.
     * @param price le prix de la ressource.
     * @param x la position X en cellules.
     * @param y la position Y en cellules.
     */
    public ResourceState(String name, int rarity, int harvestTime, boolean isAvailable, int number, int price, int x, int y) {
        this.name = name;
        this.rarity = rarity;
        this.harvestTime = harvestTime;
        this.isAvailable = isAvailable;
        this.number = number;
        this.price = price;
        this.x = x;
        this.y = y;
    }

    // Getters et Setters
    /**
     * Retourne le nom de la ressource.
     * 
     * @return le nom de la ressource en chaine de caractères, name.
     */
    public String getName() {
        return name;
    }

    /**
     * Définit le nom de ma ressource.
     * 
     * @param name le nouveau nom.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retourne la rareté de la ressource.
     * 
     * @return l'entier rarity représentant la rareté de la ressource.
     */
    public int getRarity() {
        return rarity;
    }

    /**
     * Définit la rareté de la ressource.
     * 
     * @param rarity la nouvelle rareté.
     */
    public void setRarity(int rarity) {
        this.rarity = rarity;
    }

    /**
     * Retourne le temps de récolte de la ressource.
     * 
     * @return le temps de récolte, harvestTime.
     */
    public int getHarvestTime() {
        return harvestTime;
    }

    /**
     * Définit le temps de récolte de la ressource.
     * 
     * @param harvestTime le nouveau temps de récolte.
     */
    public void setHarvestTime(int harvestTime) {
        this.harvestTime = harvestTime;
    }

    /**
     * Retourne la disponibilité de la ressource.
     * 
     * @return true si c'est disponible, false sinon.
     */
    public boolean isAvailable() {
        return isAvailable;
    }

    /**
     * Définit la disponibilité de la ressource.
     * 
     * @param isAvailable la nouvelle disponibilité.
     */
    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    /**
     * Retourne le nombre de ressource (à un endroit).
     * 
     * @return l'entier représentant le nombre de ressource.
     */
    public int getNumber() {
        return number;
    }

    /**
     * Définit le nombre de ressource.
     * 
     * @param number le nouveau nombre.
     */
    public void setNumber(int number) {
        this.number = number;
    }

    /**
     * Retourne le prix de la ressource.
     * 
     * @return l'entier price représentant le prix de la ressource.
     */
    public int getPrice() {
        return price;
    }

    /**
     * Définit le prix de la ressource.
     * 
     * @param price le nouveau prix.
     */
    public void setPrice(int price) {
        this.price = price;
    }

    /**
     * Retourne la position X de la ressource.
     * 
     * @return la position X.
     */
    public int getX() {
        return x;
    }

    /**
     * Définit la position X de la ressource.
     * 
     * @param x la nouvelle position X.
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Retourne la position Y de la ressource.
     * 
     * @return la position Y.
     */
    public int getY() {
        return y;
    }

    /**
     * Définit la position Y de la ressource.
     * 
     * @param y la nouvelle position Y.
     */
    public void setY(int y) {
        this.y = y;
    }
}