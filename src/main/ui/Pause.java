package ui;

import java.util.ArrayList;

import Save.GameState;
import Save.SaveGame;

import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.awt.*;

import core.GameWindow;

/**
 * La classe Pause représente le menu pause du jeu.
 * Elle permet de suspendre le jeu, de sauvegarder la partie, ou de quitter.
 */
public class Pause {
    private boolean isPaused;
    private Button pauseBtn;
    private ArrayList<Button> buttons;
    private Button btnResume;
    private Button btnSave;
    private Button btnQuit;

    /**
     * Constructeur par défaut de la classe Pause.
     * Initialise les boutons et leur position sur l'écran.
     */
    public Pause(){
        this.isPaused = false;
        this.buttons = new ArrayList<>();

        BufferedImage image = ResourceLoader.loadImage("buttons/pause.png");
        pauseBtn = new Button(image, GameWindow.getWidthScreen() - 50, GameWindow.getHeightScreen()-20, 65, 70, "");
        //new Button(100, statePanel.getHeight(), 120, 30, "");

        int buttonWidth = 200;
        int buttonHeight = 50;
        int centerX = GameWindow.getWidthScreen() / 2 - buttonWidth / 2;
        int centerY = GameWindow.getHeightScreen() / 2;

        btnResume = new Button(centerX, centerY - 60, buttonWidth, buttonHeight, "Resume");
        btnResume.setActionListener(() -> setPaused(false));

        btnSave = new Button(centerX, centerY, buttonWidth, buttonHeight, "Save");
        btnSave.setActionListener(() -> {
            GameState gs = new GameState();
            SaveGame.saveGame(gs);
        });

        btnQuit = new Button(centerX, centerY + 60, buttonWidth, buttonHeight, "Quit");
        btnQuit.setActionListener(() -> System.exit(0));

        buttons.add(btnResume);
        buttons.add(btnSave);
        buttons.add(btnQuit);
    }

    /**
     * Affiche le menu pause avec un fond semi-transparent et les boutons.
     *
     * @param gc le contexte graphique Graphics.
     */
    public void render(Graphics gc) {
        if (isPaused) {
            // Fond semi-transparent
            gc.setColor(new Color(0, 0, 0, 150));
            gc.fillRect(0, 0, GameWindow.getWidthScreen(), GameWindow.getHeightScreen());

            // Dessiner les boutons
            for (Button button : buttons) {
                button.render(gc);
            }
        }
    }

    /**
     * Gère les clics sur les boutons du menu pause.
     *
     * @param e l'événement de la souris MouseEvent.
     */
    public void handlePauseClick(MouseEvent e) {
        if (isPaused) {
            int mouseX = e.getX();
            int mouseY = e.getY();

            for (Button button : buttons) {
                button.handleClick(mouseX, mouseY);
            }
        }
    }

    /**
     * Retourne le bouton qui active ou désactive le menu pause.
     *
     * @return un bouton représentant le bouton pause.
     */
    public Button getPauseBtn() {
        return pauseBtn;
    }

    /**
     * Vérifie si le jeu est en pause.
     *
     * @return true si le jeu est en pause, false sinon.
     */
    public boolean getIsPaused(){
        return isPaused;
    }

    /**
     * Modifie l'état de pause du jeu.
     *
     * @param newIsPaused true pour mettre en pause, false pour reprendre.
     */
    public void setPaused(boolean newIsPaused){
        isPaused = newIsPaused;
    }
}