package ui;

import java.awt.*;
import java.awt.event.*;
import Sprite.Market;

public class MarketUi {
    private Market market; 

    private Button inventoryButton;
    private Button sellSectionButton;
    private Button buySectionButton;
    private Button closeButton; 

    private String currentSection = "INVENTORY"; 

    public MarketUi(Market market) {
        this.market = market;

        // Initialisation des boutons
        inventoryButton = new Button(50, 300, 100, 40, "Inventaire");
        sellSectionButton = new Button(50, 350, 100, 40, "Vente");
        buySectionButton = new Button(50, 400, 100, 40, "Achat");
        closeButton = new Button(market.getX() + market.getWidth() - 60, market.getY() + 10, 50, 30, "X");
    }

    // Méthode pour dessiner la fenêtre du marché
    public void render(Graphics gc) {
        if (market.isMarketOpen()) {
            // Fond semi-transparent
            gc.setColor(new Color(0, 0, 0, 50));
            gc.fillRect(market.getX(), market.getY(), market.getWidth(), market.getHeight());

            // Bordure du marché
            gc.setColor(Color.DARK_GRAY);
            gc.drawRect(market.getX(), market.getY(), market.getWidth(), market.getHeight());

            // Titre du marché
            gc.setColor(Color.WHITE);
            gc.setFont(new Font("Arial", Font.PLAIN, 16));
            gc.drawString("Market", market.getX() + 10, market.getY() + 30);

            // Afficher la somme d'argent du joueur
            gc.setColor(Color.WHITE);
            gc.setFont(new Font("Arial", Font.PLAIN, 16));
            gc.drawString("Argent: " + market.getMoney(), market.getX() + 10, market.getY() + 20);

            // Dessiner les boutons
            inventoryButton.render(gc);
            sellSectionButton.render(gc);
            buySectionButton.render(gc);
            closeButton.render(gc);

            // Rendre la section active
            switch (currentSection) {
                case "INVENTORY":
                    renderInventorySection(gc);
                    break;
                case "SELL":
                    renderSellSection(gc);
                    break;
                case "BUY":
                    renderBuySection(gc);
                    break;
            }
        }
    }

    private void renderInventorySection(Graphics gc) {
        int x = market.getX() + 10;
        int y = market.getY() + 50;

        // Titre de la section Inventaire
        gc.setColor(Color.YELLOW);
        gc.drawString("Inventaire", x, y);
        y += 20;

        // Ressources de l'inventaire
        for (String resource : market.getInventory().keySet()) {
            gc.setColor(Color.WHITE);
            gc.drawString(resource + ": " + market.getInventory().get(resource), x, y);
            y += 20;
        }
    }

    private void renderSellSection(Graphics gc) {
        int x = market.getX() + 10;
        int y = market.getY() + 50;

        // Titre de la section
        gc.setColor(Color.YELLOW);
        gc.drawString("Vente", x, y);
        y += 20;

        // Affichage des items à vendre
        for (String resource : market.getInventory().keySet()) {
            gc.setColor(Color.WHITE);
            gc.drawString(resource + ": " + market.getInventory().get(resource) + " (Prix: " + market.getPrices().get(resource) + ")", x, y);
            y += 20;
        }
    }

    private void renderBuySection(Graphics gc) {
        int x = market.getX() + 10;
        int y = market.getY() + 50;

        // Titre de la section
        gc.setColor(Color.YELLOW);
        gc.drawString("Achat", x, y);
        y += 20;

        // Ressources à acheter
        for (String resource : market.getPrices().keySet()) {
            gc.setColor(Color.WHITE);
            gc.drawString(resource + ": " + market.getPrices().get(resource), x, y);
            y += 20;
        }
    }

    public void handleMouseClick(int mouseX, int mouseY) {
        if (inventoryButton.isClicked(mouseX, mouseY)) {
            currentSection = "inventory";
        } else if (sellSectionButton.isClicked(mouseX, mouseY)) {
            currentSection = "sell";
        } else if (buySectionButton.isClicked(mouseX, mouseY)) {
            currentSection = "buy";
        } else if (closeButton.isClicked(mouseX, mouseY)) {
            market.closeMarket();
        }
    }

    public void handleMouseMove(int mouseX, int mouseY) {
        inventoryButton.setHovered(inventoryButton.isClicked(mouseX, mouseY));
        sellSectionButton.setHovered(sellSectionButton.isClicked(mouseX, mouseY));
        buySectionButton.setHovered(buySectionButton.isClicked(mouseX, mouseY));
        closeButton.setHovered(closeButton.isClicked(mouseX, mouseY));
    }
}
