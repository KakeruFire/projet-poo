package core ;
// Classe GameStatePanel : Barre d'état (vie, mana, etc.), info du joueur ...
import Sprite.* ;
import javax.swing.*;
import java.awt.*;

public class GameStatePanel extends JPanel {
    private Hero hero;

    public GameStatePanel(Hero hero) {
        this.hero = hero;
        setPreferredSize(new Dimension(800, 50));
        setBackground(Color.DARK_GRAY);
    }

    @Override
    protected void paintComponent(Graphics gc) {
        super.paintComponent(gc);
        gc.setColor(Color.WHITE);
        gc.drawString("Health: " + hero.getHealth(), 20, 25);
    }

    public void update() {
        repaint();
    }
}
