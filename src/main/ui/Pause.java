package ui;

import java.util.ArrayList;

import core.GameWindow;

public class Pause {
    private boolean isPaused;
    private ArrayList<Button> buttons;
    private Button btnResume;
    private Button btnSave;
    private Button btnQuit;
    
    public Pause(){
        this.isPaused = false;
        this.buttons = new ArrayList<>();

        int buttonWidth = 200;
        int buttonHeight = 50;
        int centerX = GameWindow.getWidthScreen() / 2 - buttonWidth / 2;
        int centerY = GameWindow.getHeightScreen() / 2;
    }

    // Création du bouton Pause dans la ScoreBar
    /*Button btnPause = new Button(width - btnWidth / 2, 20, btnWidth / 2, 30);

    public void drawPauseButton(GraphicsContext gc, int x, int y) {
        // Affichage de "Pause" à droite
        btnPause.draw(gc, "Pause", "#808080");
    }

    public void drawPauseMenu(GraphicsContext gc) {
        gc.setFill(Color.web("#FF52FF")); // J'ai mis au pif la couleur
        gc.fillRect((width - width / 2) / 2, (height - (height / 2)) / 2, width / 2, height / 2);
        gc.setFill(Color.web("#859314")); // Toujours au pif la couleur
        gc.setFont(Font.font(btnHeight));
        gc.fillText("Pause", width / 2, height / 3);

        btnMenuPrinc.draw(gc, "Home", "#123456");
        btnRetry.draw(gc, "Retry", "#123456");
        btnResume.draw(gc, "Resume", "#654321");
    }

    public void handlePauseMenu(double mouseX, double mouseY) {
        if (btnResume.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setIsPaused(false); // Reprendre la partie
            BreakOut.setInMenu(false);
        } else if (btnMenuPrinc.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setInWhichMenu(1); // Retour au menu principal
            BreakOut.setInMenu(true);
            BreakOut.setGameStarted(false);
            GameWindow.setPaused(false); // Sort de la pause
            if(BreakOut.isBossFight()){
                BreakOut.setBossFight(false);
            }
        } else if (btnRetry.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setIsPaused(false); // Reprendre la partie
            BreakOut.setInMenu(false);
            GameManager.chargerNiveau();
            BreakOut.getOst().resetMusic();
        }
    }

    public void handleClick(double mouseX, double mouseY) {
        handleRetourClick(mouseX, mouseY);
        switch (BreakOut.getInWhichMenu()) {
            case 0:
                handleMenuPrinc(mouseX, mouseY);
                break;
            case 1:
                handleWorldMenu(mouseX, mouseY);
                break;
            case 4:
                handleBossButton(mouseX, mouseY);
            case 5:
                handleGameOverMenu(mouseX, mouseY);
                break;
            case 6:
                handlePauseMenu(mouseX, mouseY);
                break;
            default:
                handleLvlMenu(mouseX, mouseY);
        }
    }*/
}
