package Sprite.ResourceType;

import Sprite.Resource;

public abstract class Minerai extends Resource {
    public Minerai(String name, int rarity, int harvestTime, int x, int y, int width, int height, String imagePath) {
        super(name, rarity, harvestTime, x, y, width, height, imagePath,1);
    }

    @Override
    public long getCooldownDuration() {
        return 5000; // Temps pour réapparaître
    }
}
