package Sprite.ResourceType;

import Sprite.Resource;

public abstract class Ruisseau extends Resource {
    private int rarityLevel; // Niveau de rareté du poisson (ex: 1 = commun, 5 = rare)

    public Ruisseau(String name, int rarity, int harvestTime, int rarityLevel, int x, int y, int width, int height, String imagePath) {
        super(name, rarity, harvestTime, x, y, width, height, imagePath,1);
        this.rarityLevel = rarityLevel;
    }

    // Retourne le niveau de rareté
    public int getRarityLevel() {
        return rarityLevel;
    }

    @Override
    public long getCooldownDuration() {
        return 4000; // Temps pour repop de nouveaux poissons
    }
}
