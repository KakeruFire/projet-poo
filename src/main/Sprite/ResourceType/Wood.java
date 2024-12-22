package Sprite.ResourceType;

import java.awt.Color;
import java.awt.Graphics;

import Sprite.Resource;
import core.GameWindow;

public class Wood extends Resource {

    private static String imagePath = "Resources/Wood.png" ;
    private static int width = 35 ;
    private static int height = 35 ;

    public Wood(int x, int y) {
        super("Wood", 1, 2000, x, y, width, height, imagePath, 50);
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

    @Override
    public void render(Graphics gc) {
        super.render(gc); // Appelle le rendu du sprite
        if (!isAvailable()) {
            gc.setColor(Color.RED); // Dessine une indication si indisponible
            gc.drawString("Indisponible", getX(), getY() - 10);
        }
    }
}