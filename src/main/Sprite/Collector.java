package Sprite;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Map.CellPanel;
import ui.ResourceLoader;

public class Collector extends Machine {
    private Resource resourceType;
    private BufferedImage collectorImg;

    public Collector(Resource resourceType, int capacity, String imagePath, int x, int y, int width, int height){
        super("Collector", capacity, imagePath, x, y, width, height);
        this.resourceType = resourceType;
        this.collectorImg = ResourceLoader.loadImage("factory.png");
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
        if (collectorImg != null) {
            gc.drawImage(collectorImg, getX() * CellPanel.CELL_SIZE, getY() * CellPanel.CELL_SIZE, getWidth(), getHeight(), null);
        } else {
            gc.setColor(Color.RED); // Couleur par défaut si l'image est introuvable
            gc.fillRect(getX() * CellPanel.CELL_SIZE, getY() * CellPanel.CELL_SIZE, getWidth(), getHeight());
        }
    }

    public boolean isClicked(int mouseX, int mouseY) {
        int screenX = getX() * CellPanel.CELL_SIZE;
        int screenY = getY() * CellPanel.CELL_SIZE;
        return mouseX >= screenX && mouseX <= screenX + getWidth() && mouseY >= screenY && mouseY <= screenY + getHeight();
    }
}
