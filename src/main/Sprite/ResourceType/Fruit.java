package Sprite.ResourceType;

import Sprite.Resource;
import core.GameWindow;

public class Fruit extends Resource {

    private static String imagePath = "Resources/Fruit.png" ;
    private static int width = 35 ;
    private static int height = 35 ;

    public Fruit(int x, int y) {
        super("Fruit", 2, 2000, x, y, width, height, imagePath, 10);
    }

    @Override
    public long getCooldownDuration() {
        return 5000; // 5 secondes de recharge pour le bois
    }

    @Override
    public void collect() {
        if (getNumber() == 0){
            setCooldownEndTime(getCooldownDuration());
            setAvailable(false);
        } else {
            GameWindow.getInv().addResource(this);
        }
    }
}
