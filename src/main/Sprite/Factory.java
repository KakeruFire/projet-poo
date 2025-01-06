package Sprite;

import java.util.ArrayList;

import Map.CellPanel;
import Map.GameMap;
import ui.Inventory;

import java.awt.Graphics;


public class Factory extends Machine{
    private int productionTime;
    private int timeLeft;
    private Resource finalProduct;
    private ArrayList<Resource> requiredResources;

    
    private static String imagePath = "Buildings/Factory.png" ;
    private static int width = 40 ;
    private static int height = 40 ;
    private static int price = 100 ;

    public Factory(int capacity, int productionTime, Resource finalProduct, ArrayList<Resource> requiredResources, int x, int y,Inventory inventory){
        super("Factory", capacity, imagePath, x, y, width, height, price,inventory);
        this.productionTime = productionTime;
        this.timeLeft = 0;
        this.finalProduct = finalProduct;
        this.requiredResources = requiredResources;
    }

    public Resource getFinalProduct() {
        return finalProduct;
    }

    @Override
    public void operate() {
        if (timeLeft > 0) {
            System.out.println("Production en cours...");
            return;
        }
        if (canProduce()) {
            consumeResources();
            addResource(finalProduct);
            timeLeft = productionTime;
            System.out.println("Production terminée : " + finalProduct.getName());
        } else {
            System.out.println("Ressources insuffisantes pour produire " + finalProduct.getName());
        }
    }

    private void consumeResources() {
        for (Resource r : requiredResources) {
            getInv().removeIf(invResource -> invResource.getName().equals(r.getName()));
        }
    }

    private boolean canProduce() {
        for (Resource r : requiredResources) {
            int count = 0;
            for (Resource invResource : getInv()) {
                if (invResource.getName().equals(r.getName())) {
                    count++;
                }
            }
            if (count == 0) {
                return false;
            }
        }
        return true;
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

    @Override
    public void update(GameMap map){
        if(timeLeft > 0){
            timeLeft--;
            operate();
        }
    }

    public void transferAllTo(Inventory targetInventory, Resource resourceType) {
        while (!isEmpty() && !targetInventory.isFull()) {
            if (removeResource(resourceType)) {
                targetInventory.addResource(resourceType);
            }
        }
    }

    public boolean removeResource(Resource r) {
        for (int i = 0; i < getInv().size(); i++) {
            if (getInv().get(i).getName().equals(r.getName())) {
                getInv().remove(i);
                System.out.println("Ressource retirée : " + r.getName());
                return true;
            }
        }
        return false;
    }
}
