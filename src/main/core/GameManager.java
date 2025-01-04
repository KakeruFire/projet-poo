package core;

import Sprite.Avatar;
import Sprite.Market;
import ui.Menu;
import Sprite.Collector;
import Sprite.ResourceType.Wood;
import Sprite.Resource;

import javax.swing.*;

public class GameManager {
    public static void main(String[] args) {
        // Affiche le menu principal
        SwingUtilities.invokeLater(GameManager::showMenu);
    }

    private static void showMenu() {
        // Crée le menu principal avec une gestion des actions
        Menu menu = new Menu(action -> {
            switch (action) {
                case "New Game" -> {
                    System.out.println("Nouvelle partie démarrée");
                    startGame();
                }
                case "Continue" -> {
                    System.out.println("Continuer une partie sauvegardée (non implémenté)");
                    startLoadedGame();
                }
                case "Settings" -> System.out.println("Afficher les paramètres (non implémenté)");
                case "Quit" -> {
                    System.out.println("Quitter le jeu");
                    System.exit(0);
                }
                default -> System.out.println("Action inconnue : " + action);
            }
        });
    }

    private static void startGame() {
        // Initialise un héros et lance une nouvelle fenêtre de jeu
        Avatar hero = new Avatar("Avatar/stay.png", 0, 0, 100, 20);
        GameWindow gameWindow = new GameWindow(hero);
        gameWindow.start();
    }

    private static void startLoadedGame(){
        GameWindow gW = new GameWindow();
        gW.start();
    }
}