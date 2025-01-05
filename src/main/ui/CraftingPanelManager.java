package ui;

import javax.swing.*;

import Sprite.RecipeBook;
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

    private MarketUi marketui ;

    public CraftingPanelManager(Inventory inventory, MarketUi marketui) {
        this.inventory = inventory;
        this.selectedResource1 = null;
        this.selectedResource2 = null;
        this.marketui = marketui ;
    }

    /**
     * Crée et retourne le panneau de crafting.
     */
    public JPanel createCraftPanel() {
        craftingPanel = new JPanel(new BorderLayout(10, 10));
        craftingPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("Craft Resources", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(60, 63, 65));
        craftingPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel gridPanel = createResourceGrid();
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        craftingPanel.add(scrollPane, BorderLayout.CENTER);

        craftButton = new JButton("Craft");
        craftButton.setFont(new Font("Arial", Font.BOLD, 14));
        craftButton.setForeground(Color.WHITE);
        craftButton.setBackground(new Color(0, 123, 255));
        craftButton.setFocusPainted(false);
        craftButton.setEnabled(false);
        craftButton.addActionListener(createCraftActionListener());
        craftingPanel.add(craftButton, BorderLayout.SOUTH);

        return craftingPanel;
    }

    /**
     * Crée une grille affichant les ressources disponibles dans l'inventaire.
     */
    private JPanel createResourceGrid() {
        JPanel gridPanel = new JPanel(new GridLayout(0, 4, 10, 10));
        gridPanel.setBackground(new Color(240, 240, 240));

        List<Resource> resources = inventory.getResources();
        for (Resource resource : resources) {
            JButton resourceButton = new JButton(new ImageIcon(resource.getResizedImage()));
            resourceButton.setToolTipText(resource.getName() + " (Qty: " + resource.getNumber() + ")");
            resourceButton.setFocusPainted(false);
            resourceButton.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            resourceButton.setBackground(Color.WHITE);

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
            button.setBorder(BorderFactory.createLineBorder(new Color(0, 123, 255), 2));
        } else if (selectedResource2 == null && resource != selectedResource1) {
            selectedResource2 = resource;
            button.setBorder(BorderFactory.createLineBorder(new Color(40, 167, 69), 2));
        }

        updateCraftButtonState();
    }

    /**
     * Crée l'action à exécuter lors du clic sur le bouton de crafting.
     */
    private ActionListener createCraftActionListener() {
        return e -> {
            if (selectedResource1 != null && selectedResource2 != null) {
                Resource result = RecipeBook.craft(selectedResource1, selectedResource2);
                if (result != null) {
                    inventory.removeResource(selectedResource1.getName(), 1);
                    inventory.removeResource(selectedResource2.getName(), 1);
                    inventory.addResource(result);
                    marketui.refreshPanel();
                    JOptionPane.showMessageDialog(craftingPanel, "Crafted: " + result.getName(), "Craft Successful", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(craftingPanel, "Invalid Recipe!", "Craft Failed", JOptionPane.ERROR_MESSAGE);
                }
                resetSelections();
                refreshCraftingPanel();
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
            if (component instanceof JScrollPane scrollPane) {
                JPanel gridPanel = (JPanel) scrollPane.getViewport().getView();
                for (Component child : gridPanel.getComponents()) {
                    if (child instanceof JButton button) {
                        button.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
                    }
                }
            }
        }

        updateCraftButtonState();
    }

    /**
     * Actualise le panneau de crafting pour refléter les changements d'inventaire.
     */
    public void refreshCraftingPanel() {
        Component[] components = craftingPanel.getComponents();
        for (Component component : components) {
            if (component instanceof JScrollPane) {
                craftingPanel.remove(component);
                break;
            }
        }

        JPanel gridPanel = createResourceGrid();
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        craftingPanel.add(scrollPane, BorderLayout.CENTER);

        craftingPanel.revalidate();
        craftingPanel.repaint();
    }
}
