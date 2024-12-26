package Sprite.ResourceType;

import Sprite.Resource;
import core.GameWindow;

public class Fruit extends Resource {

    private static String imagePath = "Resources/Fruit.png" ;

    public Fruit(int x, int y) {
        super("Fruit", 2, 2000, x, y,  imagePath, 10 ,20);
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
