package ui;

import Sprite.Avatar;
import Sprite.Resource;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SellingPanelManager {
    private final Inventory inventory; // Référence à l'inventaire du joueur
    private final Avatar avatar;      // Référence à l'avatar pour mettre à jour l'argent
    private final MarketUi marketUi ; //Reference au marche pour update les infos sur le mainPanel
    private JPanel sellingPanel;
    private JLabel totalSumLabel;     // Affiche la somme totale
    private final Map<Resource, Integer> selectedQuantities = new HashMap<>(); // Quantités sélectionnées pour chaque ressource
    private final Map<Resource, JLabel> quantityLabels = new HashMap<>();

    public SellingPanelManager(Inventory inventory, Avatar avatar, MarketUi marketui) {
        this.inventory = inventory;
        this.avatar = avatar;
        this.marketUi = marketui; // Initialiser la référence au MarketUi
    }

    public JPanel createSellingPanel() {
        sellingPanel = new JPanel(new BorderLayout(10, 10));
        sellingPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Header : Afficher l'argent du joueur
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Sell Resources", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(60, 63, 65));

        headerPanel.add(titleLabel, BorderLayout.CENTER);

        sellingPanel.add(headerPanel, BorderLayout.NORTH);

        // Grille des ressources
        JPanel gridPanel = createResourceGrid();
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        sellingPanel.add(scrollPane, BorderLayout.CENTER);

        // Footer : Affichage de la somme totale et bouton "Valider"
        JPanel footerPanel = new JPanel(new BorderLayout(10, 10));
        totalSumLabel = new JLabel("Total: 0 coins");
        totalSumLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalSumLabel.setForeground(new Color(60, 63, 65));
        footerPanel.add(totalSumLabel, BorderLayout.WEST);

        JButton validateButton = new JButton("Validate");
        validateButton.setFont(new Font("Arial", Font.BOLD, 14));
        validateButton.setForeground(Color.WHITE);
        validateButton.setBackground(new Color(0, 123, 255));
        validateButton.setFocusPainted(false);
        validateButton.addActionListener(e -> validateSale());
        footerPanel.add(validateButton, BorderLayout.EAST);

        sellingPanel.add(footerPanel, BorderLayout.SOUTH);

        return sellingPanel;
    }

    private JPanel createResourceGrid() {
        JPanel gridPanel = new JPanel(new GridLayout(0, 4, 10, 10));
        gridPanel.setBackground(new Color(240, 240, 240));

        List<Resource> resources = inventory.getResources();
        for (Resource resource : resources) {
            JPanel resourcePanel = new JPanel(new BorderLayout(5, 5));
            resourcePanel.setBackground(new Color(240, 240, 240));
            
            JButton resourceButton = new JButton(new ImageIcon(resource.getResizedImage()));
            resourceButton.setToolTipText(resource.getName() + " (Qty: " + resource.getNumber() + ")");
            resourceButton.setFocusPainted(false);
            resourceButton.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            resourceButton.setBackground(Color.WHITE);

            resourcePanel.add(resourceButton, BorderLayout.CENTER);

            JPanel controlsPanel = new JPanel(new GridLayout(1, 3, 5, 0));
            controlsPanel.setBackground(new Color(240, 240, 240));

            JButton minusButton = new JButton("-");
            minusButton.addActionListener(e -> updateQuantity(resource, -1));

            JLabel quantityLabel = new JLabel("0", SwingConstants.CENTER); // Initialisé à 0
            quantityLabel.setFont(new Font("Arial", Font.PLAIN, 14));

            JButton plusButton = new JButton("+");
            plusButton.addActionListener(e -> updateQuantity(resource, 1));

            controlsPanel.add(minusButton);
            controlsPanel.add(quantityLabel);
            controlsPanel.add(plusButton);

            resourcePanel.add(controlsPanel, BorderLayout.SOUTH);
            gridPanel.add(resourcePanel);

            selectedQuantities.put(resource, 0); // Initialiser la quantité sélectionnée à 0
            quantityLabels.put(resource, quantityLabel);
        }

        return gridPanel;
    }

    private void updateQuantity(Resource resource, int change) {
        int currentQuantity = selectedQuantities.getOrDefault(resource, 0);
        int newQuantity = Math.max(0, Math.min(currentQuantity + change, resource.getNumber())); // Ne pas dépasser la quantité disponible
        selectedQuantities.put(resource, newQuantity);

        // Mettre à jour le label de quantité associé
        JLabel quantityLabel = quantityLabels.get(resource);
        if (quantityLabel != null) {
            quantityLabel.setText(String.valueOf(newQuantity));
        }

        refreshTotalSum();
    }

    private void refreshTotalSum() {
        int totalSum = selectedQuantities.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrice() * entry.getValue())
                .sum();
        totalSumLabel.setText("Total: " + totalSum + " coins");
    }

    private void validateSale() {
        int totalSum = 0;

        for (Map.Entry<Resource, Integer> entry : selectedQuantities.entrySet()) {
            Resource resource = entry.getKey();
            int quantity = entry.getValue();
            if (quantity > 0) {
                inventory.removeResource(resource.getName(), quantity);
                totalSum += resource.getPrice() * quantity;
                marketUi.refreshPanel();
            }
        }

        avatar.addMoney(totalSum);
        marketUi.updateMoney();
        JOptionPane.showMessageDialog(
                sellingPanel,
                "You sold resources for " + totalSum + " coins!",
                "Sale Successful",
                JOptionPane.INFORMATION_MESSAGE
        );

        selectedQuantities.clear(); // Réinitialiser les sélections
        refreshSellingPanel();      // Actualiser le panneau
        refreshTotalSum();
    }


    public void refreshSellingPanel() {
        if (sellingPanel == null) return;

        Component[] components = sellingPanel.getComponents();
        for (Component component : components) {
            if (component instanceof JScrollPane) {
                sellingPanel.remove(component);
                break;
            }
        }

        JPanel gridPanel = createResourceGrid();
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        sellingPanel.add(scrollPane, BorderLayout.CENTER);

        sellingPanel.revalidate();
        sellingPanel.repaint();
    }
}
