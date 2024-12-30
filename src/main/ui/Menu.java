package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * La classe Menu représente un menu graphique principal pour une application de jeu.
 * Elle affiche des boutons interactifs pour des actions telles que "New Game",
 * "Continue", "Settings" et "Quit" sur un fond personnalisé.
 * 
 * Cette classe étend {@link JPanel} pour afficher l'interface utilisateur dans une fenêtre.
 */

public class Menu extends JPanel {
    private List<Button> buttons = new ArrayList<>();
    private Consumer<String> menuAction;

    private JFrame frame;
    private Button newGameButton;
    private Button continueButton;
    private Button settingsButton;
    private Button quitButton;

    private BufferedImage backgroundImage =ResourceLoader.loadImage("backgrounds/Menu.jpg") ;

    /** Constructeur du menu
     * 
     * @param menuAction Un {@link Consumer} qui prend le texte des boutons pour exécuter
     * une action spécifique lorsqu'un bouton est cliqué.
     */
    public Menu(Consumer<String> menuAction) {
        this.menuAction = menuAction;

        // Configuration de la fenêtre
        frame = new JFrame("Menu Principal");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.add(this); // Ajouter ce JPanel à la fenêtre
        frame.setVisible(true);

        // Ajouter les boutons
        int buttonWidth = 200;
        int buttonHeight = 50;
        int startX = (frame.getWidth() - buttonWidth) / 2;
        int startY = 150;
        int spacing = 20;

        BufferedImage newGameImage = ResourceLoader.loadImage("buttons/new_game_button.png");
        BufferedImage continueImage = ResourceLoader.loadImage("buttons/continue_button.png");
        BufferedImage settingsImage = ResourceLoader.loadImage("buttons/settings_button.png");
        BufferedImage quitImage = ResourceLoader.loadImage("buttons/quit_button.png");

        newGameButton = new Button(newGameImage, startX, startY, buttonWidth, buttonHeight, "New Game");
        continueButton = new Button(continueImage, startX, startY + buttonHeight + spacing, buttonWidth, buttonHeight, "Continue");
        settingsButton = new Button(settingsImage, startX, startY + 2 * (buttonHeight + spacing), buttonWidth, buttonHeight, "Settings");
        quitButton = new Button(quitImage, startX, startY + 3 * (buttonHeight + spacing), buttonWidth, buttonHeight, "Quit");

        buttons.add(newGameButton) ;
        buttons.add(continueButton) ;
        buttons.add(settingsButton) ;
        buttons.add(quitButton) ;

        // Gestion des événements souris
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleMouseClick(e.getX(), e.getY());
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                handleMouseHover(e.getX(), e.getY());
            }
        });
    }

    /** Méthode pour dessiner les composants du menu.
     * 
     * @param gc un objet Graphics pour dessiner les éléments graphiques.
     */
    @Override
    protected void paintComponent(Graphics gc) {
        super.paintComponent(gc);
        gc.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);

        // Titre
        gc.setColor(Color.BLACK);
        gc.setFont(new Font("Arial", Font.BOLD, 32));
        String title = "La Ferme en Folie";
        FontMetrics metrics = gc.getFontMetrics();
        int titleX = (getWidth() - metrics.stringWidth(title)) / 2;
        gc.drawString(title, titleX, 80);

        // Dessiner les boutons
        for (Button button : buttons) {
            button.render(gc);
        }
    }

    /** Méthode qui gère les clics sur les boutons.
     * 
     * @param mouseX la position X de la souris lors du clic.
     * @param mouseY la position Y de la souris lors du clic.
     */
    private void handleMouseClick(int mouseX, int mouseY) {
        for (Button button : buttons) {
            if (button.isClicked(mouseX, mouseY)) {
                if (menuAction != null) {
                    menuAction.accept(button.getText());
                }
                // Fermez la fenêtre pour les actions spécifiques
                if (button.getText().equals("New Game") || button.getText().equals("Continue")) {
                    frame.dispose(); // Fermer la fenêtre
                }
            }
        }
    }
    
    /** Méthode qui gère quand la souris survole les boutons.
     * 
     * @param mouseX la position X de la souris lors du survol.
     * @param mouseY la position Y de la souris lors du survol.
     */
    private void handleMouseHover(int mouseX, int mouseY) {
        for (Button button : buttons) {
            button.setHovered(button.isClicked(mouseX, mouseY));
        }
        repaint();
    }
}
