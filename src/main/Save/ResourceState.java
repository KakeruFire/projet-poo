package Save;

public class ResourceState {
    private String name; // Nom de la ressource (ex: "Wood", "Stone")
    private int rarity;  // Rareté de la ressource
    private int harvestTime; // Temps de récolte en ms
    private boolean isAvailable; // Disponibilité de la ressource
    private int number; // Nombre limite de ressource à un endroit
    private int price; // Prix de la ressource
    private int x; // Position X en cellules
    private int y; // Position Y en cellules

    // Constructeur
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
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRarity() {
        return rarity;
    }

    public void setRarity(int rarity) {
        this.rarity = rarity;
    }

    public int getHarvestTime() {
        return harvestTime;
    }

    public void setHarvestTime(int harvestTime) {
        this.harvestTime = harvestTime;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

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
}