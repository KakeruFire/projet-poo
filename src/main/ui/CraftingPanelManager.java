package ui ;

import javax.swing.*;

import Sprite.RecipeManager;
import Sprite.Resource;

import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class CraftingPanelManager {

    private final Inventory inventory; // Référence à l'inventaire du joueur
    private Resource selectedResource1;
    private Resource selectedResource2;
    private JButton craftButton;
    private JPanel craftingPanel;

    public CraftingPanelManager(Inventory inventory) {
        this.inventory = inventory;
        this.selectedResource1 = null;
        this.selectedResource2 = null;
    }

    /**
     * Crée et retourne le panneau de crafting.
     */
    public JPanel createCraftPanel() {
        craftingPanel = new JPanel(new BorderLayout());

        JLabel titleLabel = new JLabel("Craft Resources", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        craftingPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel gridPanel = createResourceGrid();
        craftingPanel.add(new JScrollPane(gridPanel), BorderLayout.CENTER);

        craftButton = new JButton("Craft");
        craftButton.setEnabled(false);
        craftButton.addActionListener(createCraftActionListener());
        craftingPanel.add(craftButton, BorderLayout.SOUTH);

        return craftingPanel;
    }

    /**
     * Crée une grille affichant les ressources disponibles dans l'inventaire.
     */
    private JPanel createResourceGrid() {
        JPanel gridPanel = new JPanel(new GridLayout(0, 4, 10, 10)); // 4 colonnes

        List<Resource> resources = inventory.getResources();
        System.out.println(inventory.getResources());
        for (Resource resource : resources) {
            JButton resourceButton = new JButton(new ImageIcon(resource.getResizedImage()));
            resourceButton.setToolTipText(resource.getName() + " (Qty: " + resource.getNumber() + ")");

            resourceButton.addActionListener(e -> handleResourceSelection(resource, resourceButton));
            gridPanel.add(resourceButton);
        }

        return gridPanel;
    }

    /**
     * Gère la sélection d'une ressource lors d'un clic sur son bouton.
     */
    private void handleResourceSelection(Resource resource, JButton button) {
        if (selectedResource1 == null) {
            selectedResource1 = resource;
            button.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
        } else if (selectedResource2 == null && resource != selectedResource1) {
            selectedResource2 = resource;
            button.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
        }

        updateCraftButtonState();
    }

    /**
     * Crée l'action à exécuter lors du clic sur le bouton de crafting.
     */
    private ActionListener createCraftActionListener() {
        return e -> {
            if (selectedResource1 != null && selectedResource2 != null) {
                Resource result = RecipeManager.craft(selectedResource1, selectedResource2);
                if (result != null) {
                    System.out.println("Recette trouvee" + result);
                    inventory.removeResource(selectedResource1.getName(), 10);
                    inventory.removeResource(selectedResource2.getName(), 10);
                    inventory.addResource(result);
                    JOptionPane.showMessageDialog(craftingPanel, "Crafted: " + result.getName());
                } else {
                    JOptionPane.showMessageDialog(craftingPanel, "Invalid Recipe!");
                }
                resetSelections();
                refreshCraftingPanel(); // Actualiser la grille
            }
        };
    }
    

    /**
     * Met à jour l'état du bouton "Craft" en fonction des sélections.
     */
    private void updateCraftButtonState() {
        craftButton.setEnabled(selectedResource1 != null && selectedResource2 != null);
    }

    /**
     * Réinitialise les sélections et les styles des boutons.
     */
    private void resetSelections() {
        selectedResource1 = null;
        selectedResource2 = null;

        for (Component component : craftingPanel.getComponents()) {
            if (component instanceof JButton button) {
                button.setBorder(null);
            }
        }
        updateCraftButtonState();
    }

    /**
     * Actualise le panneau de crafting pour refléter les changements d'inventaire.
     */
    public void refreshCraftingPanel() {
        // Supprime uniquement la grille existante
        Component[] components = craftingPanel.getComponents();
        for (Component component : components) {
            if (component instanceof JScrollPane) {
                craftingPanel.remove(component);
                break; // Supposons qu'il y a un seul JScrollPane
            }
        }
    
        // Ajoute une nouvelle grille avec les ressources mises à jour
        JPanel gridPanel = createResourceGrid();
        craftingPanel.add(new JScrollPane(gridPanel), BorderLayout.CENTER);
    
        craftingPanel.revalidate(); // Actualise la mise en page
        craftingPanel.repaint();    // Redessine le panneau
    }
    
}
