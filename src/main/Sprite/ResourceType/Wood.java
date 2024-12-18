package Sprite.ResourceType;

import Sprite.Resource;

public class Wood extends Resource {

    private static String imagePath = "Resources/Wood.png" ;
    private static int width = 35 ;
    private static int height = 35 ;

    public Wood(int x, int y) {
        super("Wood", 1, 2000, x, y, width, height, imagePath);
    }

    @Override
    public long getCooldownDuration() {
        return 5000; // 5 secondes de recharge pour le bois
    }

    @Override
    public void collect() {
        System.out.println("Wood collected!");
    }
}
