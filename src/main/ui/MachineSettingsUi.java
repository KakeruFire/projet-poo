package ui;

import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import Sprite.Collector;
import Sprite.Resource;

public class MachineSettingsUi {

    private Collector collector;
    private boolean isVisible;

    public MachineSettingsUi(Collector collector) {
        this.collector = collector;
        this.isVisible = false;
    }

    public void toggleVisibility() {
        this.isVisible = !this.isVisible;
    }

    public void render(Graphics gc, ArrayList<Resource> adjacentResources) {
        if (!isVisible) return;

        int settingsX = 100; // Position arbitraire
        int settingsY = 100;
        int settingsWidth = 300;
        int settingsHeight = 200;

        // Dessiner l'arrière-plan
        gc.setColor(new Color(50, 50, 50, 200));
        gc.fillRect(settingsX, settingsY, settingsWidth, settingsHeight);

        // Bordures
        gc.setColor(Color.WHITE);
        gc.drawRect(settingsX, settingsY, settingsWidth, settingsHeight);

        // Titre
        gc.setFont(new Font("Arial", Font.BOLD, 16));
        gc.drawString("Réglages de la Récolteuse", settingsX + 10, settingsY + 20);

        // Liste des ressources adjacentes
        gc.setFont(new Font("Arial", Font.PLAIN, 14));
        int yOffset = 50;
        for (int i = 0; i < adjacentResources.size(); i++) {
            Resource resource = adjacentResources.get(i);
            gc.drawString((i + 1) + ". " + resource.getName(), settingsX + 10, settingsY + yOffset);
            yOffset += 20;
        }

        // Instructions
        gc.drawString("Appuyez sur le numéro correspondant pour choisir.", settingsX + 10, settingsY + yOffset);
    }

    public void handleInput(int inputIndex, ArrayList<Resource> adjacentResources) {
        if (inputIndex >= 0 && inputIndex < adjacentResources.size()) {
            Resource selectedResource = adjacentResources.get(inputIndex);
            collector.setResourceType(selectedResource);
            System.out.println("Ressource configurée : " + selectedResource.getName());
            toggleVisibility(); // Fermer l'écran après configuration
        }
    }
}
