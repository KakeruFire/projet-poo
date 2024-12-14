package Sprite;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Sprite {
    private BufferedImage image; 
    private int x; 
    private int y; 
    private int width; 
    private int height; 

    // Constructeur sans image de Sprite

    public Sprite(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    //Constructeur avec image de Sprite

    public Sprite(String imagePath, int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;

        try {
            // Chargement de l'image depuis le classpath
            image = ImageIO.read(getClass().getResourceAsStream(imagePath));
        } catch (IOException | NullPointerException e) {
            e.printStackTrace();
            throw new IllegalArgumentException("Erreur: Impossible de charger l'image depuis " + imagePath);
        }
    }

    // Getters et setters pour position et dimensions
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    // Getter pour l'image
    public BufferedImage getImage() {
        return image;
    }

    // Méthode pour dessiner le sprite sur un Graphics
    public void render(Graphics gc) {
        if (image != null) {
            gc.drawImage(image, x, y, width, height, null);
        }
    }

    // Méthode pour déplacer le sprite
    public void move(int deltaX, int deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }
}
