/*package Sprite;

import java.awt.*;

import core.Direction;
import Map.Map;

public class Avatar2 extends Sprite {
    private int health;
    public static final int CELL_SIZE = 40; 

    public Avatar2(String imagePath, int x, int y, int width, int height) {
        super(imagePath, x, y, width, height);
        this.health = 100 ;
    }

    public int getHealth() {
        return health;
    }

    public void decreaseHealth(int amount) {
        health = Math.max(0, health - amount);
    }

    @Override
    public void render(Graphics gc) {
        if (getImage() != null) {
            // Multiplier les coordonnées par la taille d'une cellule pour convertir en pixels
            gc.drawImage(getImage(), getX() * CELL_SIZE, getY() * CELL_SIZE, CELL_SIZE, CELL_SIZE, null);
        } else {
            // Si aucune image n'est définie, utilisez une représentation par défaut (un cercle, par exemple)
            System.out.println("pas d'image trouvee");
            gc.setColor(Color.RED);
            gc.fillOval(getX() * CELL_SIZE, getY() * CELL_SIZE, CELL_SIZE, CELL_SIZE);
        }
    }
    

    /**
     * Déplace l'avatar sur la carte en fonction de la direction.
     * Vérifie que le déplacement reste dans les limites de la carte.
     *
     * @param direction La direction du déplacement (UP, DOWN, LEFT, RIGHT).
     * @param mapWidth  La largeur de la carte (en nombre de cellules).
     * @param mapHeight La hauteur de la carte (en nombre de cellules).
     * @param cellSize  La taille d'une cellule en pixels.
     */
    /*public void move(Direction direction, Map map) {
        int newX = getX();
        int newY = getY();
    
        switch (direction) {
            case UP -> newY--;
            case DOWN -> newY++;
            case LEFT -> newX--;
            case RIGHT -> newX++;
        }
    
        // Vérifie si le déplacement est valide
        if (map.canWalk(newX, newY)) {
            setX(newX);
            setY(newY);
        }

    }
    
}*/
