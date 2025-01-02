package core;
// Classe GameStatePanel : Barre d'état (vie, mana, etc.), info du joueur ...
import Sprite.*;
import ui.Inventory;
import ui.Pause;
import ui.Button;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameStatePanel extends JPanel {
    private Avatar avatar;
    private Inventory inventory;
    private Button invBtn;
    private Pause pause;
    private Button pauseBtn;

    public GameStatePanel(Avatar hero) {
        this.avatar = hero;
        this.inventory = avatar.getInventory();
        this.pause = GameWindow.getPauseMenu();

        setPreferredSize(new Dimension(800, 50));
        setBackground(Color.DARK_GRAY);
        
        invBtn = inventory.getInvBtn();
        invBtn.setActionListener(() -> toggleInventory());
        pauseBtn = pause.getPauseBtn();
        pauseBtn.setActionListener(() -> togglePause());

        // Gestion des événements de la souris pour le bouton
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                invBtn.handleClick(e.getX(), e.getY());
                pauseBtn.handleClick(e.getX(), e.getY());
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
        gc.drawString("Money: " + avatar.getMoney(), 20, 25);

        // Rendu du bouton "Inventaire"
        invBtn.render(gc);
        pauseBtn.render(gc);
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
     * Affiche ou cache le menu Pause.
     */
    private void togglePause(){
        pause.setPaused(true);
        getParent().repaint();
    }

    /**
     * Met à jour les informations affichées.
     */
    public void update() {
        repaint();
    }
}
