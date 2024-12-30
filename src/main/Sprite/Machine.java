package Sprite;

import java.util.ArrayList;

import Map.GameMap;

public abstract class Machine extends Sprite {
    private String type;
    private int capacity;
    private ArrayList<Resource> inv; // Différent de Inventory
    private boolean isInvVisible;
    private int price ;

    public Machine(String type, int capacity, String imagePath, int x, int y, int width, int height, int price) {
        super(imagePath, x, y, width, height);
        this.type = type;
        this.capacity = capacity;
        this.inv = new ArrayList<>();
        this.isInvVisible = false;
        this.price = price ;
    }

    // Getters et Setters
    public String getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isFull() {
        return inv.size() >= capacity;
    }

    public boolean isEmpty() {
        return inv.isEmpty();
    }

    public ArrayList<Resource> getInv() {
        return inv;
    }

    public boolean isInvVisible() {
        return isInvVisible;
    }

    public void toggleInvVisibility() {
        isInvVisible = !isInvVisible;
    }

    public void addResource(Resource resource) {
        if (!isFull()) {
            inv.add(resource);
        }
    }

    public boolean removeResource(Resource resource) {
        return inv.remove(resource);
    }

    // Méthodes abstraites
    public abstract void operate();

    public boolean isClicked(int mouseX, int mouseY) {
        return mouseX >= getX() && mouseX <= getX() + getWidth() && mouseY >= getY() && mouseY <= getY() + getHeight();
    }

    public abstract void update(GameMap map);
}
