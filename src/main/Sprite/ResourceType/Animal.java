package Sprite.ResourceType;

import Sprite.Resource;

public abstract class Animal extends Resource {
    private String producedResource; // Type de ressource produite (ex: "Egg", "Milk")
    private int productionInterval;  // Temps nécessaire pour produire (en ms)
    private long lastProductionTime; // Dernier moment où la ressource a été produite

    public Animal(String name, int rarity, int harvestTime, String producedResource, int productionInterval, int x, int y, int width, int height, String imagePath) {
        super(name, rarity, harvestTime, x, y, width, height, imagePath, 1);
        this.producedResource = producedResource;
        this.productionInterval = productionInterval;
        this.lastProductionTime = System.currentTimeMillis();
    }

    // Vérifie si la ressource produite est prête
    public boolean canProduce() {
        return System.currentTimeMillis() - lastProductionTime >= productionInterval;
    }

    // Produit une ressource
    public void produce() {
        if (canProduce()) {
            lastProductionTime = System.currentTimeMillis();
            System.out.println(getName() + " a produit : " + producedResource);
        } else {
            System.out.println(getName() + " n'est pas encore prêt à produire.");
        }
    }

    // Méthode abstraite pour les actions spécifiques d'un animal
    public abstract void makeSound();

    // Getter
    public String getProducedResource() {
        return producedResource;
    }

    public int getProductionInterval() {
        return productionInterval;
    }
}
