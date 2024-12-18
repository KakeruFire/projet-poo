package ui;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Classe représentant un bouton graphique utilisable dans une interface utilisateur.
 * <p>
 * Cette classe permet de dessiner un bouton avec ou sans image, d'afficher du texte, 
 * de éerer les évènements de clics et de survol de la souris.
 * </p>
 */

public class Button {
    private int x, y; // Position du bouton
    private int width, height; // Dimensions du bouton
    private BufferedImage image; // Image associée au bouton
    private String text; // Texte affiché sur le bouton
    private boolean isHovered; // Indique si le bouton est survolé
    private ButtonClickListener actionListener;

    /**
     * Constructeur de la classe Button avec une image.
     *
     * @param image  L'image a afficher sur le bouton.
     * @param x      La position X du bouton.
     * @param y      La position Y du bouton.
     * @param width  La largeur du bouton.
     * @param height La hauteur du bouton.
     * @param text   Le texte a afficher sur le bouton.
     */
    public Button(BufferedImage image, int x, int y, int width, int height, String text) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.text = text;
    }

    /**
     * Constructeur de la classe Button sans image.
     *
     * @param x      La position X du bouton.
     * @param y      La position Y du bouton.
     * @param width  La largeur du bouton.
     * @param height La hauteur du bouton.
     * @param text   Le texte à afficher sur le bouton.
     */
    public Button(int x, int y, int width, int height, String text) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.text = text;
    }

    /** Méthode pour dessiner le bouton.
     *
     * @param gc Le contexte graphique utilisé pour dessiner le bouton.
     */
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

    /** Méthode pour vérifier si un clic est sur le bouton.
     * 
     * @param mouseX Position X du clic de la souris.
     * @param mouseY Position Y du clic de la souris.
     * @return true si le clic est à l'intérieur du bouton, sinon false.
     */
    public boolean isClicked(int mouseX, int mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    /** Méthode pour gérer l'état survolé
     *
     * @param isHovered true si la souris survole le bouton, sinon false.
     */
    public void setHovered(boolean isHovered) {
        this.isHovered = isHovered;
    }

    // * Getters et setters pour position et dimensions

    /** Méthode qui renvoie la valeur de la position X.
     * 
     * @return x un entier désignant la position X.
     */
    public int getX() {
        return x;
    }

    /** Méthode qui modifie la valeur de la position X.
     * 
     * @param x Le nouvel entier désignant la position X.
     */
    public void setX(int x) {
        this.x = x;
    }

    /** Méthode qui renvoie la valeur de la position Y.
     * 
     * @return y un entier désignant la position Y.
     */
    public int getY() {
        return y;
    }

    /** Méthode qui modifie la valeur de la position Y.
     * 
     * @param y Le nouvel entier désignant la position Y.
     */
    public void setY(int y) {
        this.y = y;
    }

    /** Méthode qui renvoie la valeur de la largeur.
     * 
     * @return width un entier désignant la largeur.
     */
    public int getWidth() {
        return width;
    }

    /** Méthode qui modifie la valeur de la largeur.
     * 
     * @param width Le nouvel entier désignant la largeur.
     */
    public void setWidth(int width) {
        this.width = width;
    }

    /** Méthode qui renvoie la valeur de la hauteur.
     * 
     * @return height un entier désignant la hauteur du bouton.
     */
    public int getHeight() {
        return height;
    }

    /** Méthode qui modifie la valeur de la hauteur.
     * 
     * @param height Le nouvel entier désignant la hauteur.
     */
    public void setHeight(int height) {
        this.height = height;
    }

    /** Méthode qui renvoie le champ text.
     * 
     * @return text chaines de caratères représentant le texte du bouton.
     */
    public String getText() {
        return text;
    }

    /** Méthode qui modifie la valeur de text.
     * 
     * @param text La nouvelle chaine de caractère désignant le texte du bouton.
     */
    public void setText(String text) {
        this.text = text;
    }

    /** Méthode qui renvoie la valeur de la position Y.
     * 
     * @return image, l'image du bouton.
     */
    public BufferedImage getImage() {
        return image;
    }

    /** Méthode qui modifie l'image.
     * 
     * @param image La nouvelle image du bouton.
     */
    public void setImage(BufferedImage image) {
        this.image = image;
    }

    /**
     * Définit un listener pour gérer l'action lorsque le bouton est cliqué.
     *
     * @param listener L'implémentation de l'action à exécuter.
     */
    public void setActionListener(ButtonClickListener listener) {
        this.actionListener = listener;
    }

    // * Handle Click
    /**
     * Méthode qui appelle l'action listener si le bouton est cliqué.
     * 
     * @param mouseX position X
     * @param mouseY position Y
     */
    public void handleClick(int mouseX, int mouseY){
        if (isClicked(mouseX, mouseY) && actionListener != null){
            actionListener.onClick();
        }
    }
}
