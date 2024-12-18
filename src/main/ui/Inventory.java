package ui;

import ui.Button;
import java.awt.*;
import java.util.ArrayList;
import Sprite.Resource;

/**
 * La classe Inventory gère l'affichage des ressources possédées par le joueur
 * ainsi que le bouton pour ouvrir/fermer l'inventaire.
 */
public class Inventory {
    private ArrayList<Resource> resources; // Liste des ressources dans l'inventaire
    private boolean isVisible; // Indique si l'inventaire est actuellement affiché
    private Button invBtn; // Bouton pour ouvrir/fermer l'inventaire
    private int x, y, width, height; // Dimensions et position de l'inventaire

    /**
     * Constructeur de la classe Inventory.
     *
     * @param buttonX Position X du bouton pour ouvrir l'inventaire.
     * @param buttonY Position Y du bouton pour ouvrir l'inventaire.
     * @param buttonWidth Largeur du bouton.
     * @param buttonHeight Hauteur du bouton.
     */
    public Inventory(int buttonX, int buttonY, int buttonWidth, int buttonHeight) {
        // Initialise la liste des ressources
        resources = new ArrayList<>();
        isVisible = false;

        // Initialise les dimensions et la position de l'inventaire
        x = 100; // Position X de l'inventaire
        y = 100; // Position Y de l'inventaire // * Qui commence au coin en haut à gauche
        width = 800; // Largeur de l'inventaire
        height = 400; // Hauteur de l'inventaire

        // Initialise le bouton pour ouvrir/fermer l'inventaire
        invBtn = new Button(buttonX, buttonY, buttonWidth, buttonHeight, "Inventaire");
    }

    /**
     * Méthode qui renvoie la valeur bouléenne de l'affichage de l'inventaire.
     * 
     * @return isVisible si l'inventaire doit être affiché ou pas.
     */
    public boolean isVisible() {
        return isVisible;
    }

    public Button getInvBtn() {
        return invBtn;
    }

    /**
     * Ajoute une ressource à l'inventaire.
     *
     * @param resource La ressource à ajouter.
     */
    public void addResource(Resource resource) {
        resources.add(resource);
    }

    /**
     * Méthode qui affiche ou pas l'inventaire.
     */
    public void toggleVisibility(){
        isVisible = !isVisible;
    }

    /**
     * Méthode pour afficher/masquer l'inventaire en fonction du clic sur le bouton.
     *
     * @param mouseX Position X du clic de la souris.
     * @param mouseY Position Y du clic de la souris.
     */
    public void handleButtonClick(int mouseX, int mouseY) {
        if (invBtn.isClicked(mouseX, mouseY)) {
            isVisible = !isVisible; // Bascule l'état d'affichage
        }
    }

    /**
     * Méthode pour dessiner l'inventaire et le bouton.
     *
     * @param gc Le contexte graphique utilisé pour dessiner.
     */
    public void render(Graphics gc) {
        // Dessiner le bouton
        invBtn.render(gc);

        // Si l'inventaire est visible, dessiner l'arrière-plan et les ressources
        if (isVisible) {
            // Dessiner l'arrière-plan de l'inventaire
            gc.setColor(new Color(50, 50, 50, 200)); // Fond semi-transparent
            gc.fillRect(x, y, width, height);

            // Dessiner les bordures de l'inventaire
            gc.setColor(Color.WHITE);
            gc.drawRect(x, y, width, height);

            // Dessiner les ressources dans l'inventaire
            int padding = 10;
            int resourceSize = 50; // Taille des icônes de ressource
            int startX = x + padding;
            int startY = y + padding;
            int currentX = startX;
            int currentY = startY;

            for (Resource resource : resources) {
                // Afficher l'image de la ressource
                gc.drawImage(resource.getImage(), currentX, currentY, resourceSize, resourceSize, null);

                // Afficher le nom de la ressource
                gc.setColor(Color.WHITE);
                gc.setFont(new Font("Arial", Font.PLAIN, 12));
                gc.drawString(resource.getName(), currentX, currentY + resourceSize + 15);

                // Afficher la rareté
                gc.drawString("Rareté: " + resource.getRarity(), currentX, currentY + resourceSize + 30);

                // Mettre à jour les coordonnées pour la prochaine ressource
                currentX += resourceSize + padding;
                if (currentX + resourceSize > x + width - padding) {
                    currentX = startX;
                    currentY += resourceSize + 40; // Sauter à la ligne suivante
                }
            }
        }
    }

    /**
     * Met à jour l'état de survol du bouton en fonction de la position de la souris.
     *
     * @param mouseX Position X de la souris.
     * @param mouseY Position Y de la souris.
     */
    public void updateHoverState(int mouseX, int mouseY) {
        invBtn.setHovered(invBtn.isClicked(mouseX, mouseY));
    }
}