package Sprite;

import java.util.ArrayList;

import Map.CellPanel;
import Map.Map;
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

    public Factory(int capacity, int productionTime, Resource finalProduct, ArrayList<Resource> requiredResources, int x, int y){
        super("Factory", capacity, imagePath, x, y, width, height);
        this.productionTime = productionTime;
        this.timeLeft = 0;
        this.finalProduct = finalProduct;
        this.requiredResources = requiredResources;
    }

    public Resource getFinalProduct() {
        return finalProduct;
    }

    @Override
    public void operate(){
        if (timeLeft > 0){
            System.out.println("Produc en cours");
            return;
        }
        if(produce()){
            consume();
            addResource(finalProduct);
            timeLeft = productionTime;
            System.out.println("Production terminée : " + finalProduct.getName());
        } else {
            System.out.println("Pas assez d'ingrédients pour produire " + finalProduct.getName());
        }
    }

    private boolean produce(){
        for (Resource r : requiredResources) {
            int count = 0;
            for (Resource invResource : getInv()) {
                if(invResource.getName().equals(r.getName())){
                    count++;
                }
            }
            if(count == 0){
                return false; //Ressource manquante
            }
        }
        return true;
    }

    private void consume(){
        for (Resource r : requiredResources) {
            for (int j = 0; j < getInv().size(); j++) {
                if(getInv().get(j).getName().equals(r.getName())){
                    getInv().remove(j);
                    break; // Une seule ressource est consommé
                }
            }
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

    @Override
    public void update(Map map){
        if(timeLeft > 0){
            timeLeft--;
            if(timeLeft == 0){
                System.out.println("Produit Prêt : "+ finalProduct.getName());
            }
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
