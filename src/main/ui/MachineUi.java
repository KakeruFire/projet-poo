package ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import Sprite.Machine;
import Sprite.Resource;

public class MachineUi {

    public static void renderMachine(Graphics gc, Machine machine) {
        // Dessiner l'image de la machine
        machine.render(gc);

        // Dessiner l'inventaire si visible
        if (machine.isInvVisible()) {
            renderInventory(gc, machine);
        }
    }

    private static void renderInventory(Graphics gc, Machine machine) {
        int invX = machine.getX() + machine.getWidth() + 10;
        int invY = machine.getY();
        int invWidth = 200;
        int invHeight = 150;

        // Dessiner l'arrière-plan de l'inventaire
        gc.setColor(new Color(50, 50, 50, 200));
        gc.fillRect(invX, invY, invWidth, invHeight);

        // Bordures de l'inventaire
        gc.setColor(Color.WHITE);
        gc.drawRect(invX, invY, invWidth, invHeight);

        // Afficher les ressources dans l'inventaire
        gc.setColor(Color.WHITE);
        gc.setFont(new Font("Arial", Font.PLAIN, 12));

        int resourceY = invY + 20;
        for (Resource resource : machine.getInv()) {
            gc.drawString(resource.getName() + " (Rareté: " + resource.getRarity() + ")", invX + 10, resourceY);
            resourceY += 20;
        }

        if (machine.isEmpty()) {
            gc.drawString("Inventaire vide", invX + 10, invY + 20);
        }
    }
}
