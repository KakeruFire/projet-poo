package core; 
import Sprite.Avatar;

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

    private static final int widthScreen = 1920 ;
    private static final int heightScreen = 830 ;

    public int getWidthScreen () {
        return widthScreen ;
    }

    public int heightScreen () {
        return heightScreen ;
    }

    public GameWindow(Avatar avatar) {
        this.avatar = avatar;
        this.map = new Map(15, 35); 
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
            }
        });

        frame.setVisible(true);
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
        // Point d’entrée pour éventuels cycles de jeu
        // Par exemple : boucle de jeu si nécessaire
    }
}