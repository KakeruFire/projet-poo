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
import ui.MachineSettingsUi;
import Map.CellPanel;
import Map.GameMap;
import Save.AvatarState;
import Save.GameState;
import Save.MarketState;
import Save.ResourceState;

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
    private GameMap map;
    private KeyHandler keyHandler;
    private static Inventory inv;
    private static Pause pauseMenu;

    private MachineSettingsUi settingsUi;

    private static final int widthScreen = 1920;
    private static final int heightScreen = 830;

    private boolean running = true; // Contrôle pour arrêter la boucle de jeu
    private static final int TARGET_FPS = 60; // Fréquence cible (60 images/s)
    private static final long OPTIMAL_TIME = 1_000_000_000 / TARGET_FPS; // Temps par frame en nanosecondes

    // * Getter des dimensions de la fenêtre du jeu
    public static int getWidthScreen() {
        return widthScreen;
    }

    public static int getHeightScreen() {
        return heightScreen;
    }

    public GameWindow(Avatar avatar) {
        this.avatar = avatar;
        this.map = new GameMap(15, 31, this, avatar);
        this.keyHandler = new KeyHandler();
        this.inv = avatar.getInventory();
        this.pauseMenu = new Pause();
        Resource woodResource = new Wood(5, 5); // Exemple d'initialisation de ressource
        initialize();
    }

    private void initialize() {
        frame = new JFrame("La ferme en folie");
        frame.setUndecorated(true); // Désactiver le décorateur natif
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(widthScreen, heightScreen);
        frame.setLayout(new BorderLayout());

        frame.addKeyListener(keyHandler); // Ajouter KeyHandler

        // Panel principal pour la carte
        gamePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics gc) {
                super.paintComponent(gc);
                map.render(gc, avatar);
                if (inv.isVisible()) {
                    inv.renderContent(); // Dessiner l'inventaire si c visible
                }
            }
        };
        gamePanel.setBackground(Color.BLACK);
        frame.add(gamePanel, BorderLayout.CENTER);

        // Panel d'état du jeu (barres de vie, mana, etc.)
        statePanel = new GameStatePanel(avatar);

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

        frame.add(statePanel, BorderLayout.SOUTH);

        frame.setVisible(true);
        frame.requestFocusInWindow();
    }

    // * Méthodes de handle pour gérer les clics ou les touches du clavier
    private void handleKeyPress(KeyEvent e) {
        if (pauseMenu.getIsPaused()) {
            return; // Ne peut pas se déplacer
        }
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> avatar.move(Direction.UP, map, keyHandler);
            case KeyEvent.VK_DOWN -> avatar.move(Direction.DOWN, map, keyHandler);
            case KeyEvent.VK_LEFT -> avatar.move(Direction.LEFT, map, keyHandler);
            case KeyEvent.VK_RIGHT -> avatar.move(Direction.RIGHT, map, keyHandler);
        }

        gamePanel.repaint();
        statePanel.update();
    }

    private void handleMouseClick(MouseEvent e) {
        int mouseX = e.getX();
        int mouseY = e.getY();
        int cellX = mouseX / CellPanel.CELL_SIZE; // Convertir en coordonnées logiques
        int cellY = mouseY / CellPanel.CELL_SIZE;

        System.out.println("arriver dans moveSouris" + cellX + "  " + cellY);

        handleMouseClickMove(e);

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

    private void handleMouseClickMove(MouseEvent e) {
        int cellX = e.getX() / CellPanel.CELL_SIZE;
        int cellY = e.getY() / CellPanel.CELL_SIZE;

        System.out.println("arrive dans moveAvatar");

        if (map.canWalk(cellX, cellY)) {
            avatar.setPath(map, cellX, cellY); // Définit le chemin vers la case cliquée
        } else {
            System.out.println("La case cliquée (" + cellX + ", " + cellY + ") n'est pas walkable.");
        }
    }

    public void start() {
        Timer timer = new Timer(16, e -> updateGame()); // 60 FPS
        timer.start();
    }

    private void updateGame() {
        avatar.update(keyHandler, map); // Passe KeyHandler pour gérer les mouvements
        avatar.updateAnimation(map); // Mise à jour de l'animation de l'avatar
        for (Machine machine : map.getMachines()) {
            if (machine instanceof Collector c) {
                c.update(map);
            } else if (machine instanceof Factory f) {
                f.update(map);
            }
        }
        gamePanel.repaint();
    }

    public void stop() {
        running = false; // Arrêter la boucle de jeu
    }

    public Avatar getAvatar() {
        return avatar;
    }

    public static Inventory getInv() {
        return inv;
    }

    public static Pause getPauseMenu() {
        return pauseMenu;
    }

    /**
     * Tente de placer une machine à la position actuelle de l'avatar.
     */
    public static void attemptToPlaceMachine(Avatar avatar, GameMap gameMap, int x, int y, Machine machine) {
        if (gameMap.isAdjacentToResource(avatar.getCellX(), avatar.getCellY()) && gameMap.canWalk(x, y)) {
            gameMap.placeMachine(machine, x, y);
        } else {
            System.out.println("Cannot place machine here!");
        }
    }

    // ! Méthode de save
    private GameState createGameState() {
        GameState gameState = new GameState();

        // Sauvegarder l'état de l'avatar
        AvatarState avatarState = new AvatarState(avatar.getMoney(), avatar.getInventory(), avatar.getCellX(),
                avatar.getCellY());
        avatarState.setCellX(avatar.getCellX());
        avatarState.setCellY(avatar.getCellY());
        avatarState.setMoney(avatar.getMoney());
        avatarState.setInventory(avatar.getInventory().stream().map(Resource::getName).toList());
        gameState.setAvatar(avatarState);

        // Sauvegarder les ressources
        ArrayList<ResourceState> resourceStates = map.getResources().stream().map(resource -> {
            ResourceState state = new ResourceState();
            state.setType(resource.getType());
            state.setX(resource.getX());
            state.setY(resource.getY());
            return state;
        }).toList();
        gameState.setResources(resourceStates);

        // Sauvegarder le marché
        MarketState marketState = new MarketState();
        marketState.setX(map.getMarket().getX());
        marketState.setY(map.getMarket().getY());
        gameState.setMarket(marketState);

        return gameState;
    }
}