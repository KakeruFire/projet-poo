package Sprite;

import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;

public class Collector extends Machine {
    private Resource resourceType;
    private Image collectorImg;

    public Collector(Resource resourceType, int capacity, int x, int y, int width, int height){
        super("Collector", capacity, x, y, width, height);
        this.resourceType = resourceType;
        this.collectorImg = new ImageIcon("assets/collector.png").getImage();
    }

    @Override
    public void operate(){
        if (!isFull()){
            addResource(resourceType);
            System.out.println("Récolte + 1 " + resourceType.getName());
        } else {
            System.out.println("Inventaire plein pour cette Récolteuse.");
        }
    }

    public void render(Graphics gc){
        gc.drawImage(collectorImg, getX() * 32, getY() * 32, null);
    }
}
