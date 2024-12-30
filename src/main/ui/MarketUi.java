package ui;

import Sprite.Avatar;
import Sprite.Market;
import Sprite.Resource;
import Sprite.Collector;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MarketUi extends JFrame {
    private JPanel mainPanel;
    private JPanel inventoryPanel;
    private JPanel sellPanel;
    private JPanel buyPanel;

    private CardLayout cardLayout;
    private JLabel moneyLabel;

    private int money;
    private List<Resource> resources;
    private Inventory inventory ;

    public MarketUi(Avatar avatar, Market market, List<Resource> resources) {
        super("Market");
    
        setUndecorated(true);
        this.inventory = avatar.getInventory() ;
        this.money = avatar.getMoney();
        this.resources= ResourceFactory.getAllResources();
        System.out.println("Resources loaded: " + resources.size());
    
        // Configuration de la fenêtre principale
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    
        // Initialisation des panneaux principaux
        mainPanel = new JPanel();
        cardLayout = new CardLayout();
        mainPanel.setLayout(cardLayout);
    
        inventoryPanel = createInventoryPanel();
        sellPanel = createSimplePanel("Sell Section");
        buyPanel = createBuyPanel(); // Associer la méthode correcte
    
        mainPanel.add(inventoryPanel, "Inventory");
        mainPanel.add(sellPanel, "Sell");
        mainPanel.add(buyPanel, "Buy");
    
        // Ajouter un panneau supérieur avec des boutons de navigation
        JPanel headerPanel = createHeaderPanel(market);
    
        // Ajouter le panneau principal et l'en-tête
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(headerPanel, BorderLayout.NORTH);
        getContentPane().add(mainPanel, BorderLayout.CENTER);
    }
    

    private JPanel createHeaderPanel(Market market) {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 150, 255));

        JLabel titleLabel = new JLabel("Market", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        moneyLabel = new JLabel("Coins: " + money, SwingConstants.LEFT);
        moneyLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        moneyLabel.setForeground(Color.WHITE);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        JButton inventoryButton = new JButton("Inventory");
        JButton sellButton = new JButton("Sell");
        JButton buyButton = new JButton("Store");
        JButton closeButton = new JButton("Close");

        inventoryButton.addActionListener(e -> cardLayout.show(mainPanel, "Inventory"));
        sellButton.addActionListener(e -> cardLayout.show(mainPanel, "Sell"));
        buyButton.addActionListener(e -> cardLayout.show(mainPanel, "Buy"));
        closeButton.addActionListener(e -> {market.closeMarket() ; 
                                            dispose();
                                            });

        buttonPanel.add(inventoryButton);
        buttonPanel.add(sellButton);
        buttonPanel.add(buyButton);
        buttonPanel.add(closeButton);

        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(moneyLabel, BorderLayout.WEST);
        headerPanel.add(buttonPanel, BorderLayout.EAST);

        return headerPanel;
    }

    private JPanel createInventoryPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
    
        // Titre de l'inventaire
        JLabel titleLabel = new JLabel("Your Inventory", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel, BorderLayout.NORTH);
    
        // Conteneur pour les ressources
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, 4, 10, 10)); // 4 colonnes, espaces plus significatifs
    
        for (Resource resource : inventory.getResources()) {
            resource.initializeResizedImage(80, 80); // Ajout du redimensionnement
            JPanel resourcePanel = new JPanel();
            resourcePanel.setLayout(new BorderLayout());
            resourcePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        
            // Crée une nouvelle étiquette pour l'image
            JLabel imageLabel = new JLabel(new ImageIcon(resource.getResizedImage()));
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
            // Nom de la ressource
            JLabel nameLabel = new JLabel(resource.getName(), SwingConstants.CENTER);
            nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
            // Quantité et rareté
            JPanel infoPanel = new JPanel();
            infoPanel.setLayout(new GridLayout(2, 1));
            JLabel quantityLabel = new JLabel("Qty: " + resource.getNumber(), SwingConstants.CENTER);
            quantityLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            JLabel rarityLabel = new JLabel("Rarity: " + resource.getRarity(), SwingConstants.CENTER);
            rarityLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
            infoPanel.add(quantityLabel);
            infoPanel.add(rarityLabel);
        
            // Ajouter les composants au panneau de la ressource
            resourcePanel.add(imageLabel, BorderLayout.CENTER);
            resourcePanel.add(nameLabel, BorderLayout.NORTH);
            resourcePanel.add(infoPanel, BorderLayout.SOUTH);
        
            // Ajouter au panneau de la grille
            gridPanel.add(resourcePanel);
        }
        
    
        // Ajout d'une barre de défilement
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    

    private JPanel createSimplePanel(String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel, BorderLayout.CENTER);

        return panel;
    }

    public void updateMoney(int newMoney) {
        this.money = newMoney;
        moneyLabel.setText("Coins: " + money);
    }

    private JPanel createBuyPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
    
        JLabel titleLabel = new JLabel("Buy Items", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titleLabel, BorderLayout.NORTH);
    
        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, 4, 5, 5)); // 4 colonnes avec marges réduites
    
        // Ajouter les ressources disponibles à l'achat
        for (Resource resource : resources) {
            resource.initializeResizedImage(80, 80); // Ajout du redimensionnement
            JPanel resourcePanel = new JPanel();
            resourcePanel.setLayout(new BorderLayout());
            resourcePanel.setPreferredSize(new Dimension(100, 120)); // Taille compacte des cellules
    
            JLabel imageLabel = new JLabel(new ImageIcon(resource.getResizedImage()));
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
            resourcePanel.add(imageLabel, BorderLayout.CENTER);
    
            JLabel nameLabel = new JLabel(resource.getName(), SwingConstants.CENTER);
            resourcePanel.add(nameLabel, BorderLayout.NORTH);
    
            JButton buyButton = new JButton("Buy");
            buyButton.addActionListener(e -> {
                if (money >= resource.getPrice()) {
                    if (!inventory.isFull()) {
                        money -= resource.getPrice();
                        updateMoney(money);
                        inventory.addResource(resource);
                        JOptionPane.showMessageDialog(this, "You bought: " + resource.getName());
                    } else {
                        JOptionPane.showMessageDialog(this, "Your inventory is full!");
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Not enough money!");
                }
            });
    
            resourcePanel.add(buyButton, BorderLayout.SOUTH);
            gridPanel.add(resourcePanel);
        }
    
        // Ajouter une option pour acheter une récolteuse
        JPanel collectorPanel = new JPanel();
        collectorPanel.setLayout(new BorderLayout());
        collectorPanel.setPreferredSize(new Dimension(100, 120)); // Taille compacte des cellules
    
        JLabel collectorImageLabel = new JLabel(new ImageIcon("path/to/collector/image.png")); // Remplacer par l'image réelle
        collectorImageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        collectorPanel.add(collectorImageLabel, BorderLayout.CENTER);
    
        JLabel collectorNameLabel = new JLabel("Collector", SwingConstants.CENTER);
        collectorPanel.add(collectorNameLabel, BorderLayout.NORTH);
    
        JButton collectorBuyButton = new JButton("Buy");
        collectorBuyButton.addActionListener(e -> {
            int collectorPrice = 50; // Définir le prix de la récolteuse
            if (money >= collectorPrice) {
                if (!inventory.isFull()) {
                    money -= collectorPrice;
                    updateMoney(money);
    
                    // Ajouter une nouvelle récolteuse à l'inventaire
                    Collector collector = new Collector(null, 10, 0, 0); // Ajuster les paramètres si nécessaire
                    inventory.addMachine(collector);
    
                    JOptionPane.showMessageDialog(this, "You bought a Collector!");
                } else {
                    JOptionPane.showMessageDialog(this, "Your inventory is full!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Not enough money!");
            }
        });
    
        collectorPanel.add(collectorBuyButton, BorderLayout.SOUTH);
        gridPanel.add(collectorPanel);
    
        // Ajouter une barre de défilement pour le panneau des achats
        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setPreferredSize(new Dimension(600, 400)); // Taille fixe de la grille
        panel.add(scrollPane, BorderLayout.CENTER);
    
        return panel;
    }
        
}
