package Sprite;

import java.awt.Graphics;

import Map.CellPanel;
import Map.Map;
import core.GameWindow;
import ui.Inventory;

public class Collector extends Machine {
    private Resource resourceType;
    private long collectionTime;
    private long lastCollectionTime;

    private static String imagePath = "Buildings/Collector.png" ;
    private static int width = 40 ;
    private static int height = 40 ;

    public Collector(Resource resourceType, int capacity, int x, int y){
        super("Collector", capacity, imagePath, x, y, width, height);
        this.resourceType = resourceType;
        this.collectionTime = 1000;
        this.lastCollectionTime = 0;
    }

    public Resource getResourceType() {
        return resourceType;
    }

    @Override
    public void operate(){
        if (!isFull()){
            System.out.println("(Récolteuse) Récolte en cours...");
            checkAndHarvest(GameWindow.getMap());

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

    public void transferAllTo(Inventory targetInventory, Resource resourceType) {
        while (!isEmpty() && !targetInventory.isFull()) {
            if (removeResource(resourceType)) {
                targetInventory.addResource(resourceType);
                System.out.println("Ressources transférées au héros (depuis la Récolteuse)");
            }
        }
    }

    public boolean removeResource(Resource r){
        for (int i = 0; i < getInv().size(); i++) {
            if (getInv().get(i).getName().equals(r.getName())){
                getInv().remove(i);
                System.out.println("Ressource retirée : " + resourceType.getName());
                return true;
            }
        }
        return false;
    }

    public void checkAndHarvest(Map map) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;
                Resource resource = map.getResourceAt(getX() + dx, getY() + dy);
                if (resource != null && resource.isAvailable()) {
                    resource.collect();
                    addResource(resource);
                }
            }
        }
    }

    public void update(Map map){
        if (!isFull()){
            checkAndHarvest(map);
            lastCollectionTime++;
            if(lastCollectionTime >= collectionTime){
                addResource(resourceType);
                lastCollectionTime = 0;
            }
        } else {
            System.out.println("Récolteuse : Inventaire plein");
        }
    }
}
