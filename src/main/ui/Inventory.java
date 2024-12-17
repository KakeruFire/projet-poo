package ui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import Sprite.Sprite; // Importation de la classe Sprite pour dessiner les ressources visuelles

/**
 * Classe Inventory permettant au joueur d'accéder à son inventaire ou à celui d'une machine.
 */
public class Inventory extends JPanel {
    // Liste des ressources
    private List<Resource> resources;

    /**
     * Classe interne pour représenter une ressource avec son nom, sa quantité et son sprite visuel.
     */
    private static class Resource {
        private String name;
        private int amount;
        private Sprite sprite;

        public Resource(String name, int amount, Sprite sprite) {
            this.name = name;
            this.amount = amount;
            this.sprite = sprite;
        }

        public String getName() {
            return name;
        }

        public int getAmount() {
            return amount;
        }

        public void addAmount(int value) {
            this.amount += value;
        }

        public void subtractAmount(int value) {
            this.amount -= value;
        }

        public Sprite getSprite() {
            return sprite;
        }
    }

    /**
     * Constructeur pour initialiser un inventaire vide.
     */
    public Inventory() {
        this.resources = new ArrayList<>();
        setLayout(new BorderLayout());
        setBackground(Color.LIGHT_GRAY);
        updateInventoryDisplay();
    }

    /**
     * Ajouter une ressource à l'inventaire avec son sprite.
     *
     * @param resourceName Nom de la ressource.
     * @param amount       Quantité à ajouter.
     * @param sprite       Sprite représentant visuellement la ressource.
     */
    public void addResource(String resourceName, int amount, Sprite sprite) {
        if (amount <= 0) return;

        for (Resource resource : resources) {
            if (resource.getName().equals(resourceName)) {
                resource.addAmount(amount);
                updateInventoryDisplay();
                return;
            }
        }
        resources.add(new Resource(resourceName, amount, sprite));
        updateInventoryDisplay();
    }

    /**
     * Retirer une ressource de l'inventaire.
     *
     * @param resourceName Nom de la ressource.
     * @param amount       Quantité à retirer.
     */
    public void removeResource(String resourceName, int amount) {
        if (amount <= 0) return;

        for (int i = 0; i < resources.size(); i++) {
            Resource resource = resources.get(i);
            if (resource.getName().equals(resourceName)) {
                if (resource.getAmount() <= amount) {
                    resources.remove(i);
                } else {
                    resource.subtractAmount(amount);
                }
                updateInventoryDisplay();
                return;
            }
        }
    }

    /**
     * Combiner les ressources d'un autre inventaire avec celui-ci.
     *
     * @param otherInventory Inventaire à fusionner.
     */
    public void combineResources(Inventory otherInventory) {
        for (Resource otherResource : otherInventory.getResources()) {
            addResource(otherResource.getName(), otherResource.getAmount(), otherResource.getSprite());
        }
    }

    /**
     * Obtenir la quantité d'une ressource.
     *
     * @param resourceName Nom de la ressource.
     * @return Quantité de la ressource, 0 si absente.
     */
    public int getResourceAmount(String resourceName) {
        for (Resource resource : resources) {
            if (resource.getName().equals(resourceName)) {
                return resource.getAmount();
            }
        }
        return 0;
    }

    /**
     * Obtenir toutes les ressources de l'inventaire.
     *
     * @return Liste des ressources.
     */
    public List<Resource> getResources() {
        return new ArrayList<>(resources); // Retourne une copie pour éviter les modifications externes
    }

    /**
     * Mettre à jour l'affichage de l'inventaire dans le JPanel.
     */
    private void updateInventoryDisplay() {
        this.removeAll();

        JPanel resourcePanel = new JPanel();
        resourcePanel.setLayout(new GridLayout(resources.size(), 1));

        for (Resource resource : resources) {
            JPanel resourceContainer = new JPanel(new FlowLayout(FlowLayout.LEFT));

            if (resource.getSprite() != null) {
                JLabel spriteLabel = new JLabel(new ImageIcon(resource.getSprite().getImage()));
                spriteLabel.setPreferredSize(new Dimension(resource.getSprite().getWidth(), resource.getSprite().getHeight()));
                resourceContainer.add(spriteLabel);
            }

            JLabel resourceLabel = new JLabel(resource.getName() + ": " + resource.getAmount());
            resourceLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            resourceContainer.add(resourceLabel);

            resourcePanel.add(resourceContainer);
        }

        if (resources.isEmpty()) {
            JLabel emptyLabel = new JLabel("L'inventaire est vide.");
            emptyLabel.setFont(new Font("Arial", Font.ITALIC, 16));
            resourcePanel.add(emptyLabel);
        }

        this.add(resourcePanel, BorderLayout.CENTER);
        this.revalidate();
        this.repaint();
    }
}
