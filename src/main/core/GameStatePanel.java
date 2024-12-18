package core;
// Classe GameStatePanel : Barre d'état (vie, mana, etc.), info du joueur ...
import Sprite.*;
import ui.Inventory;
import ui.ResourceLoader;
import ui.Button;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameStatePanel extends JPanel {
    private Avatar avatar;
    private Inventory inventory;
    private Button invBtn;

    public GameStatePanel(Avatar hero, Inventory inventory) {
        this.avatar = hero;
        this.inventory = inventory;

        setPreferredSize(new Dimension(800, 50));
        setBackground(Color.DARK_GRAY);
        
        invBtn = inventory.getInvBtn();
        invBtn.setActionListener(() -> toggleInventory());

        // Gestion des événements de la souris pour le bouton
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                invBtn.handleClick(e.getX(), e.getY());
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                // Met à jour l'état "survolé" du bouton
                invBtn.setHovered(invBtn.isClicked(e.getX(), e.getY()));
                repaint(); // Repeindre pour mettre à jour l'état visuel
            }
        });
    }

    @Override
    protected void paintComponent(Graphics gc) {
        super.paintComponent(gc);

        // Affichage des informations de l'avatar
        gc.setColor(Color.WHITE);
        gc.drawString("Health: " + avatar.getHealth(), 20, 25);

        // Rendu du bouton "Inventaire"
        invBtn.render(gc);
    }

    /**
     * Affiche ou cache l'inventaire.
     */
    private void toggleInventory() {
        inventory.toggleVisibility();
        // Forcer un repaint pour afficher ou cacher l'inventaire
        getParent().repaint(); // Repaint le parent (GamePanel)
    }

    /**
     * Met à jour les informations affichées.
     */
    public void update() {
        repaint();
    }
}
