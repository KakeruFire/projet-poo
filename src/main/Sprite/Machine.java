package Sprite;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.util.ArrayList;

import Map.GameMap;

public abstract class Machine extends Sprite {
    private String type;
    private int capacity;
    private ArrayList<Resource> inv; // Différent de Inventory
    private boolean isInvVisible;
    
    public Machine(String type, int capacity, String imagePath, int x, int y, int width, int height){
        super(imagePath,x, y, width, height);
        this.type = type;
        this.capacity = capacity;
        this.inv = new ArrayList<>();
        this.isInvVisible = false;
    }

    // * Getter
    public String getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isFull(){
        return inv.size() >= capacity;
    }

    public boolean isEmpty(){
        return inv.isEmpty(); // On appelle la méthode isEmpty() de ArrayList
    }

    public ArrayList<Resource> getInv() {
        return inv;
    }

    public boolean isInvVisible() {
        return isInvVisible;
    }

    public void toggleInvVisibility(){
        isInvVisible = !isInvVisible;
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

    public abstract void update(GameMap map);
    
    public void renderInv(Graphics gc){
        if (isInvVisible) {
            int invX = getX() + getWidth() + 10; // Position à côté de la machine
            int invY = getY();
            int invWidth = 200;
            int invHeight = 150;

            // Dessiner l'arrière-plan de l'inventaire
            gc.setColor(new Color(50, 50, 50, 200));
            gc.fillRect(invX, invY, invWidth, invHeight);

            // Bordures de l'inventaire
            gc.setColor(Color.WHITE);
            gc.drawRect(invX, invY, invWidth, invHeight);

            // Affichage des ressources dans l'inventaire
            gc.setColor(Color.WHITE);
            gc.setFont(new Font("Arial", Font.PLAIN, 12));

            int resourceY = invY + 20;
            for (Resource resource : inv) {
                gc.drawString(resource.getName() + " (Rareté: " + resource.getRarity() + ")", invX + 10, resourceY);
                resourceY += 20;
            }

            if (isEmpty()) {
                gc.drawString("Inventaire vide", invX + 10, invY + 20);
            }
        }
    }
}