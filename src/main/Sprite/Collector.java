package Sprite;

import java.awt.Graphics;
import Map.CellPanel;

public class Collector extends Machine {
    private Resource resourceType;
    private int collectionTime;
    private int timeLeft;

    private static String imagePath = "Buildings/Collector.png" ;
    private static int width = 35 ;
    private static int height = 35 ;

    public Collector(Resource resourceType, int capacity, int x, int y){
        super("Collector", capacity, imagePath, x, y, width, height);
        this.resourceType = resourceType;
        this.collectionTime = 1000;
        this.timeLeft = collectionTime;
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

    @Override
    public void render(Graphics gc){
        super.render(gc) ;
    }

    public boolean isClicked(int mouseX, int mouseY) {
        int screenX = getX() * CellPanel.CELL_SIZE;
        int screenY = getY() * CellPanel.CELL_SIZE;
        return mouseX >= screenX && mouseX <= screenX + getWidth() && mouseY >= screenY && mouseY <= screenY + getHeight();
    }
}
