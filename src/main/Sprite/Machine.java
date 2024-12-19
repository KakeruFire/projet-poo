package Sprite;

import java.util.ArrayList;

public abstract class Machine extends Sprite {
    private String type;
    private int capacity;
    private ArrayList<Resource> inv; // Différent de Inventory

    
    public Machine(String type, int capacity, String imagePath, int x, int y, int width, int height){
        super(imagePath,x, y, width, height);
        this.type = type;
        this.capacity = capacity;
        this.inv = new ArrayList<>();
    }

    public String getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isFull(){
        return inv.size() >= capacity;
    }

    public ArrayList<Resource> getInv() {
        return inv;
    }

    public void addResource(Resource resource) {
        if (!isFull()) {
            inv.add(resource);
            System.out.println("Ajout de : " + resource.getName());
        } else {
            System.out.println("Inventaire plein pour " + type);
        }
    }

    public abstract void operate();

    public boolean isClicked(int mouseX, int mouseY){
        return mouseX >= getX() && mouseX <= getX() + getWidth() && mouseY >= getY() && mouseY <= getY() + getHeight();
    }
    
}