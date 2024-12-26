
package Sprite.ResourceType;

import Sprite.Resource;

public abstract class Terre extends Resource {
    private String derivedProduct; // Produit dérivé (ex: "Farine" pour "Blé")
    
    public Terre(String name, int rarity, int harvestTime, String derivedProduct, int x, int y, int width, int height, String imagePath) {
        super(name, rarity, harvestTime, x, y, width, height, imagePath,1);
        this.derivedProduct = derivedProduct;
    }

    // Retourne le produit dérivé
    public String getDerivedProduct() {
        return derivedProduct;
    }

    @Override
    public long getCooldownDuration() {
        return 3000; // Temps générique pour replanter ou restaurer
    }
}
