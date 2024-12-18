package core ;
// Classe GameStatePanel : Barre d'état (vie, mana, etc.), info du joueur ...
import Sprite.* ;
import javax.swing.*;
import java.awt.*;

public class GameStatePanel extends JPanel {
    private Avatar avatar;

    public GameStatePanel(Avatar hero) {
        this.avatar = hero;
        setPreferredSize(new Dimension(800, 50));
        setBackground(Color.DARK_GRAY);
    }

    @Override
    protected void paintComponent(Graphics gc) {
        super.paintComponent(gc);
        gc.setColor(Color.WHITE);
        gc.drawString("Health: " + avatar.getHealth(), 20, 25);
        GameWindow.getInvBtn().render(gc);
    }

    public void update() {
        repaint();
    }
}
