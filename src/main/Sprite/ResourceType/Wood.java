package Sprite.ResourceType;

import Sprite.Resource;

public class Wood extends Resource {
    public Wood(int x, int y, int width, int height, String imagePath) {
        super("Wood", 1, 2000, x, y, width, height, imagePath);
    }

    @Override
    public long getCooldownDuration() {
        return 5000; // 5 secondes de recharge pour le bois
    }
}
