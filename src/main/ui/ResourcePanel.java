package ui ;

import javax.swing.*;
import java.awt.*;
import Sprite.Resource;

public class ResourcePanel extends JPanel {
    private Resource resource;
    private int resourceSize = 64; // Taille des cases des ressources

    public ResourcePanel(Resource resource) {
        this.resource = resource;
        setPreferredSize(new Dimension(resourceSize + 20, resourceSize + 50)); // Ajuster pour inclure le texte
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D gc = (Graphics2D) g;

        // Dessiner les bordures des cases
        gc.setColor(Color.GRAY);
        gc.drawRect(10, 10, resourceSize, resourceSize); // Case de ressource

        // Dessiner l'icône de la ressource
        gc.drawImage(resource.getImage(), 11, 11, resourceSize - 2, resourceSize - 2, null);

        // Afficher le nom de la ressource sous l'icône
        gc.setColor(Color.BLACK);
        gc.setFont(new Font("Arial", Font.PLAIN, 12));
        gc.drawString(resource.getName(), 10, resourceSize + 25);

        // Afficher la rareté sous le nom
        gc.drawString("Rareté: " + resource.getRarity(), 10, resourceSize + 40);
    }
}
