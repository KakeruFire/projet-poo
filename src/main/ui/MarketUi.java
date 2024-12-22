package ui;

import Sprite.Avatar;
import Sprite.Market;
import Sprite.Resource;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

public class MarketUi  {
    private int x, y, width, height;
    private Font titleFont = new Font("Arial", Font.BOLD, 24);
    private Font textFont = new Font("Arial", Font.PLAIN, 14);
    private Color backgroundColor = new Color(255, 224, 178); // Couleur orange clair
    private Color borderColor = new Color(200, 100, 50);      // Couleur brun
    private Color titleColor = Color.WHITE;

    private String title = "Market"; // Titre du marché
    private String subtitle = "Coins :"; // Sous-titre
    private String currentSection = "Inventory" ;

    private int money ;
    private Inventory inventory;

    private Button inventoryBtn ;
    private Button sellBtn ;
    private Button buyBtn ;
    private Button closeBtn ;

    public MarketUi(int width, int height, Inventory inventory, Avatar avatar, Market market) {
        this.x = (1500 - width)/2;
        this.y = (730 - height)/2;
        this.width = width;
        this.height = height;
        this.inventory = inventory;
        this.money = avatar.getMoney() ;

        BufferedImage closeImage = ResourceLoader.loadImage("buttons/close.png");
        closeBtn = new Button(closeImage, x+width-50, height/2 -125, 30, 30, "");
        inventoryBtn = new Button(x-100, y+100, 100, 50, "Inventory");
        sellBtn = new Button(x-100, y +250, 100, 50, "Sell");
        buyBtn = new Button(x-100, y+400, 100, 50, "Store");

            // Ajout du listener pour le bouton close
        closeBtn.setActionListener(() -> {
            market.closeMarket(); // Fermer le marché
        });

        inventoryBtn.setActionListener(() -> {
            currentSection = "Inventory"; // Fermer le marché
        });

        sellBtn.setActionListener(() -> {
            currentSection = "Sell"; // Fermer le marché
        });

        buyBtn.setActionListener(() -> {
            currentSection = "Store"; // Fermer le marché
        });
    }

    public void paintComponent(Graphics g) {
        // Dessiner le fond
        g.setColor(backgroundColor);
        g.fillRect(x, y, width, height);

        // Dessiner la bordure
        g.setColor(borderColor);
        g.drawRect(x, y, width - 1, height - 1);

        // Dessiner la bannière
        renderBanner(g);

        switch (currentSection) {
            case "Inventory":
                renderInventory(g);
                break;
    
            case "Store":
                renderBuySection(g);
                break;
    
            case "Sell":
                renderSellSection(g);
                break;
    
            default:
                // Si aucune section n'est valide, afficher un message ou ne rien faire
                g.setColor(Color.RED);
                g.drawString("Invalid Section", x + 10, y + 30);
                break;
        }
    }

    private void renderBanner(Graphics g) {
        int bannerHeight = 50;

        inventoryBtn.render(g);
        sellBtn.render(g);
        buyBtn.render(g);

        // Fond de la bannière
        g.setColor(new Color(0, 150, 255)); // Bleu pour la bannière
        g.fillRect(x, y, width, bannerHeight);

        // Texte de la bannière
        g.setFont(titleFont);
        g.setColor(titleColor);
        g.drawString(title, x+(width-100)/2, y+30);

        g.setFont(textFont);
        g.setColor(Color.WHITE);
        g.drawString(subtitle + money, x+20, y+35);

        closeBtn.render(g);
    }

    private void renderInventory(Graphics g) {
        // Couleur de fond pour l'inventaire
        g.setColor(new Color(240, 240, 240));
        g.fillRect(x + 20, y + 60, width - 40, height - 80);

        // Titre de l'inventaire
        g.setFont(titleFont);
        g.setColor(Color.BLACK);
        g.drawString("Your Inventory", x + 30, y + 90);

        // Dimensions des cases
        int cellWidth = 120;
        int cellHeight = 100;
        int padding = 10; // Espacement entre les cellules
        int columns = (width - 40) / (cellWidth + padding); // Nombre de colonnes dynamiques
        int slotX = x + 30; // Position initiale en X
        int slotY = y + 120; // Position initiale en Y

        // Affichage des ressources
        g.setFont(textFont);

        int col = 0; // Compteur de colonnes
        for (Resource resource : inventory.getRessources()) {
            // Dessin de la cellule
            g.setColor(new Color(200, 200, 200));
            g.fillRoundRect(slotX, slotY, cellWidth, cellHeight, 10, 10);

            // Bordure de la cellule
            g.setColor(Color.BLACK);
            g.drawRoundRect(slotX, slotY, cellWidth, cellHeight, 10, 10);

            // Affichage de l'image
            g.drawImage(resource.getImage(), slotX + 10, slotY + 10, 50, 50, null);

            // Affichage du texte (nom de la ressource)
            g.setColor(Color.BLACK);
            g.drawString(resource.getName(), slotX + 70, slotY + 35);

            // Déplacement pour la prochaine cellule
            col++;
            if (col >= columns) { // Passer à la ligne suivante
                col = 0;
                slotX = x + 30;
                slotY += cellHeight + padding;
            } else { // Avancer dans la même ligne
                slotX += cellWidth + padding;
            }
        }
    }


    private void renderBuySection(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawString("Buy Section", x + 10, y + 50);
    
        int slotX = x + 20;
        int slotY = y + 70;

        System.out.println("Entree dans Sell");
    
        /*for (Map.Entry<String, Integer> entry : prices.entrySet()) {
            String resourceName = entry.getKey();
            int price = entry.getValue();
    
            g.drawString(resourceName + ": " + price + " $", slotX, slotY);
            slotY += 20; // Espacement entre les produits
        }*/
    }

    private void renderSellSection(Graphics g) {
        g.setColor(Color.BLACK);
        g.drawString("Sell Section", x + 10, y + 50);
    
        int slotX = x + 20;
        int slotY = y + 70;

    
        /*for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            String resourceName = entry.getKey();
            int quantity = entry.getValue();
            int price = prices.getOrDefault(resourceName, 0);
    
            g.drawString(resourceName + " (" + quantity + "): " + price + " $", slotX, slotY);
            slotY += 20; // Espacement entre les produits
        }*/
    }
    
    public void handleMouseClick(int mouseX, int mouseY) {
        closeBtn.handleClick(mouseX, mouseY);
        inventoryBtn.handleClick(mouseX, mouseY);
        sellBtn.handleClick(mouseX, mouseY);
        buyBtn.handleClick(mouseX, mouseY);
    }
    
}
