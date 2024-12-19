package Sprite;

import java.util.ArrayList;
import java.awt.image.BufferedImage;
import java.awt.Graphics;

import ui.ResourceLoader;

public class Factory extends Machine{
    private int productionTime;
    private int timeLeft;
    private Resource finalProduct;
    private ArrayList<Resource> requiredResources;

    
    private static String imagePath = "Buildings/Factory.png" ;
    private static int width = 35 ;
    private static int height = 35 ;

    public Factory(int capacity, int productionTime, Resource finalProduct, ArrayList<Resource> requiredResources, int x, int y){
        super("Factory", capacity, imagePath, x, y, width, height);
        this.productionTime = productionTime;
        this.timeLeft = 0;
        this.finalProduct = finalProduct;
        this.requiredResources = requiredResources;
    }

    @Override
    public void operate(){
        if (timeLeft > 0){
            timeLeft--;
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
            if(!getInv().contains(r)){
                return false;
            }
        }
        return true;
    }

    private void consume(){
        for (Resource r : requiredResources) {
            getInv().remove(r);
        }
    }

    @Override
    public void render(Graphics gc){
        super.render(gc) ;
    }
}
