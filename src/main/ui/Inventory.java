package ui;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import Sprite.Resource;

/**
 * La classe Inventory gère l'affichage des ressources possédées par le joueur
 * ainsi que le bouton pour ouvrir/fermer l'inventaire.
 */
public class Inventory {
    private Resource selectedResource; // Ressource actuellement sélectionnée
    private ArrayList<Resource> resources; // Liste des ressources dans l'inventaire
    private boolean isVisible; // Indique si l'inventaire est actuellement affiché
    private Button invBtn; // Bouton pour ouvrir/fermer l'inventaire
    private int x, y, width, height; // Dimensions et position de l'inventaire
    private int capacity;

    /**
     * Constructeur de la classe Inventory.
     *
     */
    public Inventory() {
        BufferedImage inventoryImage = ResourceLoader.loadImage("buttons/inventory.png");
        resources = new ArrayList<>();
        isVisible = false;
        this.capacity = 10 ;
    
        // Initialisation des dimensions et de la position
        width = 800; // Largeur de l'inventaire
        height = 400; // Hauteur de l'inventaire
        x = (1500 - width) / 2; // Centrage horizontal
        y = (730 - height) / 2; // Centrage vertical
    
        // Initialisation du bouton dans Inventory
        invBtn = new Button(inventoryImage, 1450, -12, 65, 70, "");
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

    public  ArrayList<Resource> getRessources(){
        return resources ;
    }

    public void addResource(Resource resource) {
        for (Resource res : resources) {
            if (res.getName().equals(resource.getName())) {
                res.increaseNumber(1); // Si la ressource existe déjà, augmentez son nombre
                return;
            }
        }
        resources.add(resource); // Ajoutez une nouvelle ressource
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
     * Méthode qui renvoie si l'inventaire est rempli ou non.
     * 
     * @return true si la taille de 'resources' est supérieure ou égale à capacity, sinon false.
     */
    public boolean isFull(){
        return resources.size() >= capacity;
    }

    /**
     * Méthode pour dessiner l'inventaire et le bouton.
     *
     * @param gc Le contexte graphique utilisé pour dessiner.
     */
    public void render(Graphics gc) {
        if (isVisible) {
            // Arrière-plan semi-transparent de l'inventaire
            gc.setColor(new Color(50, 50, 50, 200)); // Fond semi-transparent
            gc.fillRect(x, y, width, height);
    
            // Bordure de l'inventaire
            gc.setColor(Color.WHITE);
            gc.drawRect(x, y, width, height);
    
            // Titre "Inventaire" en haut de l'inventaire
            gc.setColor(Color.WHITE);
            gc.setFont(new Font("Arial", Font.BOLD, 18));
            String title = "Inventaire";
            int titleWidth = gc.getFontMetrics().stringWidth(title);
            gc.drawString(title, x + (width - titleWidth) / 2, y + 25); // Centré en haut
    
            // Bouton "Fermer" à droite de l'inventaire
            int buttonWidth = 80;
            int buttonHeight = 30;
            int buttonX = x + width - buttonWidth - 10; // Espace de 10 pixels du bord
            int buttonY = y + 10; // Juste en dessous du titre
    
            // Dessiner le bouton "Fermer"
            gc.setColor(new Color(255, 0, 0, 150)); // Couleur rouge semi-transparente
            gc.fillRect(buttonX, buttonY, buttonWidth, buttonHeight);
            gc.setColor(Color.WHITE);
            gc.drawRect(buttonX, buttonY, buttonWidth, buttonHeight);
            gc.drawString("Fermer", buttonX + 20, buttonY + 20); // Centrer le texte
    
            // Définir un espacement et la taille des ressources
            int padding = 10;
            int resourceSize = 50; // Taille des icônes de ressource
            int startX = x + padding;
            int startY = y + padding + 40; // Un peu plus bas pour faire de la place pour le titre et le bouton
            int currentX = startX;
            int currentY = startY;
    
            // Nombre maximum de colonnes basé sur la largeur de l'inventaire
            int maxCols = (width - 2 * padding) / (resourceSize + padding);
            int currentCol = 0;
    
            // Afficher les ressources dans une grille
            for (Resource resource : resources) {
                // Dessiner les bordures des cases
                gc.setColor(Color.GRAY);
                gc.drawRect(currentX, currentY, resourceSize, resourceSize); // Case de ressource
    
                // Dessiner l'icône de la ressource à l'intérieur de la case
                gc.drawImage(resource.getImage(), currentX + 1, currentY + 1, resourceSize - 2, resourceSize - 2, null); // Avec un léger espace
    
                // Afficher le nom de la ressource sous l'icône
                gc.setColor(Color.WHITE);
                gc.setFont(new Font("Arial", Font.PLAIN, 12));
                gc.drawString(resource.getName(), currentX, currentY + resourceSize + 15);
    
                // Afficher la rareté sous le nom
                gc.drawString("Rareté: " + resource.getRarity(), currentX, currentY + resourceSize + 30);
    
                // Mettre à jour la position pour la prochaine ressource
                currentX += resourceSize + padding;
                currentCol++;
    
                if (currentCol >= maxCols) {
                    currentCol = 0;
                    currentX = startX;
                    currentY += resourceSize + 40; // Passer à la ligne suivante
                }
            }
    
            // Zone d'informations sur la ressource sélectionnée
            if (selectedResource != null) {
                int infoBoxX = x + width + padding;
                int infoBoxY = y + padding;
                int infoBoxWidth = 200;
                int infoBoxHeight = 100;
    
                // Dessiner une box pour les infos
                gc.setColor(new Color(0, 0, 0, 150));
                gc.fillRect(infoBoxX, infoBoxY, infoBoxWidth, infoBoxHeight);
                gc.setColor(Color.WHITE);
                gc.drawRect(infoBoxX, infoBoxY, infoBoxWidth, infoBoxHeight);
    
                // Afficher le nom de la ressource sélectionnée
                gc.setFont(new Font("Arial", Font.BOLD, 14));
                gc.drawString("Nom: " + selectedResource.getName(), infoBoxX + 10, infoBoxY + 20);
    
                // Afficher la rareté
                gc.drawString("Rareté: " + selectedResource.getRarity(), infoBoxX + 10, infoBoxY + 40);
            }
        }
    }  

    /**
     * Retourne la quantité d'une ressource spécifique dans l'inventaire.
     *
     * @param resourceName Le nom de la ressource.
     * @return La quantité de la ressource, ou 0 si elle n'existe pas.
     */
    public int getQuantity(String resourceName) {
        for (Resource resource : resources) {
            if (resource.getName().equals(resourceName)) {
                return resource.getNumber();
            }
        }
        return 0; // Retourne 0 si la ressource n'est pas trouvée
    }
    

    /**
     * Retourne une vue sous forme de Map des ressources et de leurs quantités.
     *
     * @return Une Map où les clés sont les noms des ressources et les valeurs leurs quantités.
     */
    public Map<String, Integer> getResourcesMap() {
        Map<String, Integer> resourcesMap = new HashMap<>();
        for (Resource resource : resources) {
            resourcesMap.put(resource.getName(), resource.getNumber());
        }
        return resourcesMap;
    }

}