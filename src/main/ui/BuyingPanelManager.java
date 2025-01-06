package ui;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import Sprite.Avatar;
import Sprite.Resource;
import Sprite.Collector;

public class BuyingPanelManager {

    private final Avatar avatar;
    private final Inventory inventory;
    private final MarketUi marketUi;
    private final List<Resource> resources;

    private JPanel buyingPanel;

    public BuyingPanelManager(Avatar avatar, Inventory inventory, MarketUi marketUi) {
        this.avatar = avatar;
        this.inventory = inventory;
        this.marketUi = marketUi;
        this.resources = ResourceFactory.getAllResources();
        System.out.println(resources) ;
    }

    public JPanel createBuyPanel() {
        buyingPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Buy Items", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        buyingPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(0, 4, 5, 5));

        // Ajouter les ressources disponibles à l'achat
        for (Resource resource : resources) {
            resource.initializeResizedImage(80, 80); // Ajout du redimensionnement
            gridPanel.add(createResourcePanel(resource));
        }

        // Ajouter le panneau du collecteur
        gridPanel.add(createCollectorPanel());

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setPreferredSize(new Dimension(600, 400));
        buyingPanel.add(scrollPane, BorderLayout.CENTER);

        return buyingPanel;
    }

    private JPanel createResourcePanel(Resource resource) {
        JPanel resourcePanel = new JPanel(new BorderLayout());
        resourcePanel.setPreferredSize(new Dimension(100, 120));

        JLabel imageLabel = new JLabel(new ImageIcon(resource.getResizedImage()));
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
            resourcePanel.add(imageLabel, BorderLayout.CENTER);

        JLabel nameLabel = new JLabel(resource.getName(), SwingConstants.CENTER);
        resourcePanel.add(nameLabel, BorderLayout.NORTH);

        JButton buyButton = new JButton("Buy");
        buyButton.addActionListener(e -> handlePurchase(resource.getName(), resource.getPrice(),
                () -> inventory.addResource(resource)));

        resourcePanel.add(buyButton, BorderLayout.SOUTH);
        return resourcePanel;
    }

    private JPanel createCollectorPanel() {
        JPanel collectorPanel = new JPanel(new BorderLayout());
        collectorPanel.setPreferredSize(new Dimension(100, 120));

        JLabel collectorImageLabel = new JLabel(new ImageIcon("assets/Images/Buildings/Collector.png"));
        collectorImageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        collectorPanel.add(collectorImageLabel, BorderLayout.CENTER);

        JLabel collectorNameLabel = new JLabel("Collector", SwingConstants.CENTER);
        collectorPanel.add(collectorNameLabel, BorderLayout.NORTH);

        JButton collectorBuyButton = new JButton("Buy");
        collectorBuyButton.addActionListener(e -> handlePurchase("Collector", 50, () -> {
            Collector collector = new Collector(null, 10, 0, 0,inventory);
            inventory.addMachine(collector);
        }));

        collectorPanel.add(collectorBuyButton, BorderLayout.SOUTH);
        return collectorPanel;
    }

    private void handlePurchase(String itemName, int price, Runnable onSuccess) {
        if (avatar.getMoney() >= price) {
            if (!inventory.isFull()) {
                avatar.setMoney(avatar.getMoney() - price);
                JOptionPane.showMessageDialog(buyingPanel, "You bought: " + itemName);
                marketUi.updateMoney();
                onSuccess.run();
                marketUi.refreshPanel();
            } else {
                JOptionPane.showMessageDialog(null, "Your inventory is full!");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Not enough money!");
        }
    }
}
