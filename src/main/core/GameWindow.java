package core;

import Sprite.Avatar;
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
    private Avatar avatar;
    private Map map;
    private Inventory inv;
    private JDialog invDialog;

    private static final int widthScreen = 1920 ;
    private static final int heightScreen = 830 ;

    private boolean running = true; // Contrôle pour arrêter la boucle de jeu
    private static final int TARGET_FPS = 60; // Fréquence cible (60 images/s)
    private static final long OPTIMAL_TIME = 1_000_000_000 / TARGET_FPS; // Temps par frame en nanosecondes

    public int getWidthScreen () {
        return widthScreen ;
    }

    public int heightScreen () {
        return heightScreen ;
    }

    public GameWindow(Avatar avatar) {
        this.avatar = avatar;
        this.map = new Map(15, 35); 
        this.inv = new Inventory();
        initialize();
    }

    private void initialize() {
        frame = new JFrame("La ferme en folie");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize( widthScreen, heightScreen);
        frame.setLayout(new BorderLayout());

        // Panel principal pour la carte
        gamePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics gc) {
                super.paintComponent(gc);
                map.render(gc, avatar);
            }
        };
        gamePanel.setBackground(Color.BLACK);
        frame.add(gamePanel, BorderLayout.CENTER);

        // Panel d'état du jeu (barres de vie, mana, etc.)
        statePanel = new GameStatePanel(avatar);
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
            case KeyEvent.VK_UP -> avatar.move(Direction.UP, map);
            case KeyEvent.VK_DOWN -> avatar.move(Direction.DOWN, map);
            case KeyEvent.VK_LEFT -> avatar.move(Direction.LEFT, map);
            case KeyEvent.VK_RIGHT -> avatar.move(Direction.RIGHT, map);
        }

        gamePanel.repaint();
        statePanel.update();
    }

    public void start() {
        Timer timer = new Timer(16, e -> updateGame()); // 60 FPS
        timer.start();
    }
    
    private void updateGame() {
        avatar.update(); // Mettre à jour la position de l'avatar
        gamePanel.repaint(); // Redessiner la carte et l'avatar
    }
    

    private void renderGame() {
        // Redessiner les composants graphiques
        gamePanel.repaint();
        statePanel.update();
    }

    public void stop() {
        running = false; // Arrêter la boucle de jeu
    }
}