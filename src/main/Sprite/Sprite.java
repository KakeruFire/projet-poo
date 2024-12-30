package Sprite;

import java.awt.*;
import java.awt.image.BufferedImage;

import Map.CellPanel;
import ui.ResourceLoader;

/**
 * La classe Sprite représente un objet graphique avec une image, des dimensions,
 * et des coordonnées dans un espace 2D.
 * <p>
 * Un Sprite peut être dessiné sur un composant graphique, déplacé, et utilisé
 * pour représenter des entités visuelles dans un jeu ou une interface graphique.
 * </p>
 */

public class Sprite {
    private BufferedImage image; 
    private BufferedImage resizedImage;
    private int x; 
    private int y; 
    private int width; 
    private int height; 

    /** Constructeur sans image de Sprite.
     *
     * @param x entier représentant la position X initial du Sprite.
     * @param y entier représentant la position Y initial du Sprite.
     * @param width entier représentant la largeur du Sprite.
     * @param height entier représentant la hauteur du Sprite.
     */
    public Sprite(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /** Constructeur avec image de Sprite.
     *
     * @param imagePath chaine de caratères représentant le chemin d'accès à l'image.
     * @param x entier représentant la position X initial du Sprite.
     * @param y entier représentant la position Y initial du Sprite.
     * @param width entier représentant la largeur du Sprite.
     * @param height entier représentant la hauteur du Sprite.
     */
    public Sprite(String imagePath, int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;

        // Chargement de l'image via ResourceLoader
        this.image = ResourceLoader.loadImage(imagePath);
        if (this.image == null) {
            throw new IllegalArgumentException("Erreur : Impossible de charger l'image depuis " + imagePath);
        }
        this.resizedImage = resizeImage(image, CellPanel.CELL_SIZE, CellPanel.CELL_SIZE);
    }

    // * Getters et setters pour position et dimensions

    /** Méthode qui renvoie la position X du Sprite.
     * 
     * @return x coordonnée X.
     */
    public int getX() {
        return x;
    }

    /** Méthode qui modifie la position X du Sprite.
     * 
     * @param x nouvelle coordonnée X.
     */
    public void setX(int x) {
        this.x = x;
    }

    /** Méthode qui renvoie la position Y du Sprite.
     * 
     * @return y coordonnée Y.
     */
    public int getY() {
        return y;
    }

    /** Méthode qui modifie la position Y du Sprite.
     * 
     * @param y nouvelle coordonnée Y.
     */
    public void setY(int y) {
        this.y = y;
    }


    public int getCellX() {
        return x / CellPanel.CELL_SIZE;
    }

    public int getCellY() {
        return y / CellPanel.CELL_SIZE;
    }

    public void setCellX(int cellX) {
        this.x = cellX * CellPanel.CELL_SIZE;  // Conversion de la cellule en pixels
    }
    
    public void setCellY(int cellY) {
        this.y = cellY * CellPanel.CELL_SIZE;  // Conversion de la cellule en pixels
    }
    

    /** Méthode qui renvoie la largeur du Sprite.
     * 
     * @return width largeur du sprite.
     */
    public int getWidth() {
        return width;
    }

    /** Méthode qui modifie la largeur du Sprite.
     * 
     * @param width nouvelle largeur.
     */
    public void setWidth(int width) {
        this.width = width;
    }

    /** Méthode qui renvoie la hauteur du Sprite.
     * 
     * @return height hauteur du sprite.
     */
    public int getHeight() {
        return height;
    }

    /** Méthode qui modifie la hauteur du Sprite.
     * 
     * @param height nouvelle hauteur.
     */
    public void setHeight(int height) {
        this.height = height;
    }

    // * Getter pour l'image

    /** Méthode qui renvoie l'image du Sprite.
     * 
     * @return image.
     */
    public BufferedImage getImage() {
        return image;
    }

    /** Méthode pour dessiner le sprite sur un Graphics.
     * 
     * @param gc contexte graphique sur lequel dessiner le sprite.
     */
    public void render(Graphics gc) {
        if (image != null) {
            gc.drawImage(resizedImage, x, y, CellPanel.CELL_SIZE, CellPanel.CELL_SIZE, null);
        }
    }

    /**
     * Méthode utilitaire pour redimensionner une image.
     * @param originalImage L'image d'origine.
     * @param width         La largeur cible.
     * @param height        La hauteur cible.
     * @return L'image redimensionnée.
     */
    public BufferedImage resizeImage(BufferedImage originalImage, int width, int height) {
        if (originalImage == null) return null;

        BufferedImage resized = new BufferedImage(width, height, originalImage.getType());
        Graphics2D g2d = resized.createGraphics();
        g2d.drawImage(originalImage, 0, 0, width, height, null);
        g2d.dispose();
        return resized;
    }

    /**
     * Méthode appelée pour redimensionner l'image du sprite lorsque `CELL_SIZE` change.
     */
    public void updateSize() {
        this.resizedImage = resizeImage(image, CellPanel.CELL_SIZE, CellPanel.CELL_SIZE);
    }

    /** Méthode pour déplacer le sprite.
     * 
     * @param deltaX déplacement en X.
     * @param deltaY déplacement en Y.
     */
    public void move(int deltaX, int deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public void setPositionInCells(int cellX, int cellY) {
        this.x = cellX * CellPanel.CELL_SIZE;
        this.y = cellY * CellPanel.CELL_SIZE;
    }
}
