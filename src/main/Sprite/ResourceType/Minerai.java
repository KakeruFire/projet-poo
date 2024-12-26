package Sprite.ResourceType;

import Sprite.Resource;

public abstract class Minerai extends Resource {
    public Minerai(String name, int rarity, int harvestTime, int x, int y, String imagePath, int price) {
        super(name, rarity, harvestTime, x, y, imagePath,1, price);
    }

    @Override
    public long getCooldownDuration() {
        return 5000; // Temps pour réapparaître
    }
}
