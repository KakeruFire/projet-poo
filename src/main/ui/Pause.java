package ui;

import core.GameWindow;

public class Pause {
    private String imagePath = "buttons/settings_button.png"; // Juste pour tester 
    Button btnSave = new Button(GameWindow.getWidthscreen() - 10, GameWindow.getHeightscreen() - 5, 40, 30, imagePath);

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
