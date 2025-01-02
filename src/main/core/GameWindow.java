package core;

import Sprite.Avatar;
import Sprite.Market;
import Sprite.Collector;
import Sprite.Factory;
import Sprite.Machine;
import Sprite.Resource;
import Sprite.Sprite;
import Sprite.ResourceType.Wood;
import ui.Inventory; // Pour afficher l'inventaire
import ui.Pause;
import Map.CellPanel;
import Map.Map;
import ui.Button;

import javax.swing.*;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class GameWindow {
    private JFrame frame;
    private JPanel gamePanel;
    private static GameStatePanel statePanel;
    private Avatar avatar;
    private Map map;
    private static Button invBtn;
    private static Inventory inv;
    private static Pause pauseMenu;
    private static Button pauseBtn;
    private ArrayList<Sprite> sprites;
    private static final int widthScreen = 1920;
    private static final int heightScreen = 830;

    private boolean running = true; // Contrôle pour arrêter la boucle de jeu
    private static final int TARGET_FPS = 60; // Fréquence cible (60 images/s)
    private static final long OPTIMAL_TIME = 1_000_000_000 / TARGET_FPS; // Temps par frame en nanosecondes

    public static int getWidthScreen() {
        return widthScreen;
    }

    public static int getHeightScreen() {
        return heightScreen;
    }

    public GameWindow(Avatar avatar) {
        this.avatar = avatar;
        this.map = new Map(15, 31, this, avatar);
        this.pauseMenu = new Pause();

        inv = avatar.getInventory();
        Resource woodResource = new Wood(5, 5); // Exemple d'initialisation de ressource
        map.spawnCollector(woodResource, 10); // Ajoute un collecteur sur la carte
        initialize();
    }

    private void initialize() {
        frame = new JFrame("La ferme en folie");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(widthScreen, heightScreen);
        frame.setLayout(new BorderLayout());
        frame.setResizable(true); // Permet le redimensionnement manuel de la fenêtre

        // Panel principal pour la carte
        gamePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics gc) {
                super.paintComponent(gc);
                map.render(gc, avatar);
                if (inv.isVisible()) {
                    inv.render(gc); // Dessiner l'inventaire si c visible
                }
                if (pauseMenu.getIsPaused()){
                    pauseMenu.render(gc); // Affiche le Menu Pause si activé
                }
            }
        };
        gamePanel.setBackground(Color.BLACK);
        frame.add(gamePanel, BorderLayout.CENTER);

        // Gérer les événements de redimensionnement de la fenêtre
        frame.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                // Réaction lors du redimensionnement
                Dimension newSize = frame.getContentPane().getSize();
                resizeGameComponents(newSize);
            }
        });

        gamePanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Convertir les coordonnées de la souris en cellules
                int cellX = e.getX() / CellPanel.CELL_SIZE;
                int cellY = e.getY() / CellPanel.CELL_SIZE;

                // Pour gérer les clics dans le menu pause
                if (pauseMenu.getIsPaused()){
                    pauseMenu.handlePauseClick(e);
                }else{
                    handleMouseClick(e);
                }

                // Rechercher une machine à ces coordonnées
                Machine clickedMachine = map.getMachineAt(cellX, cellY);
                if (clickedMachine != null) {
                    System.out.println("Machine détectée : " + clickedMachine.getType());
                    // Exemple d'action : opérer la machine
                    if (clickedMachine instanceof Collector collector) {
                        collector.transferAllTo(inv, collector.getResourceType());
                    } else if (clickedMachine instanceof Factory factory) {
                        factory.transferAllTo(inv, factory.getFinalProduct());
                    }
                } else {
                    System.out.println("Aucune machine trouvée à (" + cellX + ", " + cellY + ")");
                }
            }
        });

        // Panel d'état du jeu (barres de vie, mana, etc.)
        statePanel = new GameStatePanel(avatar) {
            @Override
            protected void paintComponent(Graphics gc){
                super.paintComponent(gc);
                pauseMenu.getPauseBtn().render(gc);
            }
        };

        gamePanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleMouseClick(e);
            }
        });

        // Gestion des entrées clavier
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e);
            }
        });

        invBtn = new Button(100, statePanel.getHeight(), 120, 30, "Inventaire");
        invBtn.setActionListener(() -> toggleInventory());
        pauseBtn = pauseMenu.getPauseBtn();
        pauseBtn.setActionListener(() -> togglePause());

        statePanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        statePanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                invBtn.handleClick(e.getX(), e.getY());
                pauseBtn.handleClick(e.getX(), e.getY());
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                // Optionnel : gérer l'état survolé
                invBtn.setHovered(invBtn.isClicked(e.getX(), e.getY()));
                statePanel.repaint(); // Repeindre pour mettre à jour l'état visuel
            }
        });

        frame.add(statePanel, BorderLayout.SOUTH);

        frame.setVisible(true);
        frame.requestFocusInWindow();
    }

    /**
     * Affiche ou cache l'inventaire.
     */
    private void toggleInventory() {
        inv.toggleVisibility();
        gamePanel.repaint();
        statePanel.repaint();
    }

    private void togglePause(){
        pauseMenu.setPaused(true);
        gamePanel.repaint();
        statePanel.repaint();
    }

    // * Méthodes de handle pour gérer les clics ou les touches du clavier
    private void handleKeyPress(KeyEvent e) {
        if(pauseMenu.getIsPaused()){
            return; // Pas d'action si le jeu est en pause
        }
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> avatar.move(Direction.UP, map);
            case KeyEvent.VK_DOWN -> avatar.move(Direction.DOWN, map);
            case KeyEvent.VK_LEFT -> avatar.move(Direction.LEFT, map);
            case KeyEvent.VK_RIGHT -> avatar.move(Direction.RIGHT, map);
        }

        gamePanel.repaint();
        statePanel.update();
    }

    private void handleMouseClick(MouseEvent e) {
        int mouseX = e.getX();
        int mouseY = e.getY();
        int cellX = e.getX() / CellPanel.CELL_SIZE; // Convertir en coordonnées logiques
        int cellY = e.getY() / CellPanel.CELL_SIZE;

        // Vérifier si une ressource a été cliquée
        for (Resource resource : map.getRessources()) {
            if (resource.getCellX() == cellX && resource.getCellY() == cellY) {
                avatar.interactWithResource(resource, map.getRessources());
                break;
            }
        }
        // Vérification du marché
        Market market = map.getMarket();
        if (map.isMarketAdjacent(avatar.getCellX(), avatar.getCellY(), market.getCellX(), market.getCellY())) {
            market.openMarket();
            if (market.isMarketOpen()) {
                market.getMarketUi().handleMouseClick(mouseX, mouseY);
            }
        } else {
            market.closeMarket();
        }

        // Vérifier si une machine a été cliquée
        for (Machine machine : map.getMachines()) {
            if (machine.getX() == cellX && machine.getY() == cellY && avatar.isAdjacentTo(cellX, cellY)) {
                System.out.println("Machine trouvée : " + machine.getClass().getSimpleName());
                if (machine instanceof Collector collector) {
                    System.out.println("Action sur un Collector.");
                    collector.operate(); // Opérer la récolte
                    collector.transferAllTo(inv, collector.getResourceType()); // Transfert au joueur
                } else if (machine instanceof Factory factory) {
                    System.out.println("Action sur une Factory.");
                    factory.operate(); // Démarrer la production
                    factory.transferAllTo(inv, factory.getFinalProduct()); // Transfert des produits au joueur
                }
                gamePanel.repaint();
                return; // Sortir après traitement
            }
        }

        // Aucune ressource ni machine n'a été trouvée
        System.out.println("Aucun élément interactif trouvé à (" + cellX + ", " + cellY + ").");
    }

    private void resizeGameComponents(Dimension newSize) {
        int newCellSize = Math.min(newSize.width / map.getCols(), newSize.height / map.getRows());
        CellPanel.setCellSize(newCellSize, sprites); // Hypothèse : une méthode statique pour ajuster la taille des cellules
        gamePanel.repaint(); // Repeindre après redimensionnement
        statePanel.repaint();
    }

    public void start() {
        Timer timer = new Timer(16, e -> updateGame()); // 60 FPS
        timer.start();
    }

    private void updateGame() {
        avatar.update(); // Mettre à jour la position de l'avatar
        for (Machine machine : map.getMachines()) {
            if (machine instanceof Collector c) {
                c.update(map); // Appeler la méthode update des machines (collecteurs)
            } else if (machine instanceof Factory f) {
                f.update(map);
            }
        }
        gamePanel.repaint(); // Redessiner la carte et l'avatar
    }

    public void stop() {
        running = false; // Arrêter la boucle de jeu
    }

    // * Getter des dimensions de la fenêtre du jeu
    public static int getWidthscreen() {
        return widthScreen;
    }

    public static int getHeightscreen() {
        return heightScreen;
    }

    // * Getter des autres champs
    public static Button getInvBtn() {
        return invBtn;
    }

    public Avatar getAvatar() {
        return avatar;
    }

    public static Inventory getInv() {
        return inv;
    }

    public static GameStatePanel getStatePanel() {
        return statePanel;
    }
}