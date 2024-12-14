package core;

import Sprite.Hero;
import ui.Menu;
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
                case "Continue" -> System.out.println("Continuer une partie sauvegardée (non implémenté)");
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
        Hero hero = new Hero("John", 100, 50); // Exemple de héros
        GameWindow gameWindow = new GameWindow(hero);
        gameWindow.start();
    }
}
