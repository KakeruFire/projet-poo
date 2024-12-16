package ui;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Button {
    private int x, y; // Position du bouton
    private int width, height; // Dimensions du bouton
    private BufferedImage image; // Image associée au bouton
    private String text; // Texte affiché sur le bouton
    private boolean isHovered; // Indique si le bouton est survolé

    // Constructeur
    public Button(BufferedImage image, int x, int y, int width, int height, String text) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.text = text;
    }

    // Constructeur sans image
    public Button(int x, int y, int width, int height, String text) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.text = text;
    }

    // Méthode pour dessiner le bouton
    public void render(Graphics gc) {
        // Dessiner l'image si elle est disponible
        if (image != null) {
            gc.drawImage(image, x, y, width, height, null);
        } else {
            // Dessiner un bouton par défaut (rectangle)
            gc.setColor(isHovered ? Color.LIGHT_GRAY : Color.GRAY);
            gc.fillRect(x, y, width, height);
        }

        // Dessiner le texte
        gc.setColor(Color.BLACK);
        gc.setFont(new Font("Arial", Font.BOLD, 16));
        FontMetrics metrics = gc.getFontMetrics();
        int textX = x + (width - metrics.stringWidth(text)) / 2;
        int textY = y + (height - metrics.getHeight()) / 2 + metrics.getAscent();
        gc.drawString(text, textX, textY);
    }

    // Méthode pour vérifier si un clic est sur le bouton
    public boolean isClicked(int mouseX, int mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    // Méthode pour gérer l'état survolé
    public void setHovered(boolean isHovered) {
        this.isHovered = isHovered;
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

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public BufferedImage getImage() {
        return image;
    }

    public void setImage(BufferedImage image) {
        this.image = image;
    }
}
