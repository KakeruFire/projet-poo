package core; 
import Sprite.Hero; // Pour utiliser Hero
import ui.Inventory; // Pour afficher l'inventaire

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import Map.Map;

public class GameWindow {
    private JFrame frame;
    private JPanel gamePanel;
    private GameStatePanel statePanel;
    private Hero hero;
    private Map map;
    private Inventory inv;
    private JDialog invDialog;

    public GameWindow(Hero hero) {
        this.hero = hero;
        this.map = new Map(15, 35); 
        this.inv = new Inventory();
        initialize();
    }

    private void initialize() {
        frame = new JFrame("La ferme en folie");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize( 1920, 830);
        frame.setLayout(new BorderLayout());

        // Panel principal pour la carte
        gamePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics gc) {
                super.paintComponent(gc);
                map.render(gc, hero);
            }
        };
        gamePanel.setBackground(Color.BLACK);
        frame.add(gamePanel, BorderLayout.CENTER);

        // Panel d'état du jeu (barres de vie, mana, etc.)
        statePanel = new GameStatePanel(hero);
        frame.add(statePanel, BorderLayout.SOUTH);

        // Gestion des entrées clavier
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e);
                if (e.getKeyCode() == KeyEvent.VK_I) {
                    toggleInventory();
                }
            }
        });
        frame.setVisible(true);
        frame.requestFocusInWindow();
    }

    /**
     * Affiche ou cache l'inventaire.
     */
    private void toggleInventory() {
        if (invDialog == null || !invDialog.isVisible()) {
            showInventory();
        } else {
            invDialog.dispose();
        }
    }

    /**
     * Affiche l'inventaire dans une fenêtre flottante.
     */
    private void showInventory() {
        invDialog = new JDialog(frame, "Inventaire", false);
        invDialog.setSize(300, 400);
        invDialog.setLocationRelativeTo(frame);
        invDialog.add(inv);
        invDialog.setFocusableWindowState(false); // Empêche le focus de bloquer le KeyListener
        invDialog.setVisible(true);
    }

    private void handleKeyPress(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> hero.move(Direction.UP);
            case KeyEvent.VK_DOWN -> hero.move(Direction.DOWN);
            case KeyEvent.VK_LEFT -> hero.move(Direction.LEFT);
            case KeyEvent.VK_RIGHT -> hero.move(Direction.RIGHT);
        }
        gamePanel.repaint();
        statePanel.update();
    }

    public void start() {
        // Point d’entrée pour éventuels cycles de jeu
        // Par exemple : boucle de jeu si nécessaire
        frame.setVisible(true);
    }
}